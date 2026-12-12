package randomdrawing.generator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

import randomdrawing.figure.Figure;
import randomdrawing.model.DrawingParameters;
import randomdrawing.model.FigureType;

/** Генерирует набор случайных фигур по входным параметрам. */
public class RandomDrawingGenerator {

    /** Создает генератор. Своего состояния он не хранит. */
    public RandomDrawingGenerator() {
        // инициализация не требуется
    }

    /**
     * Создает фигуры в нужном количестве и перемешивает порядок их отрисовки.
     *
     * @param parameters параметры рисунка
     * @return список фигур
     */
    public List<Figure> generate(DrawingParameters parameters) {
        Random random = createRandom(parameters.seed());
        PointSampler sampler = new PointSampler(random, parameters.area(), parameters.density());
        FigureFactory factory = new FigureFactory(random, sampler, parameters.area());

        List<Figure> figures = parameters.counts().entrySet().stream()
                .flatMap(entry -> createFigures(factory, entry.getKey(), entry.getValue()))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        Collections.shuffle(figures, random);
        return figures;
    }

    private Stream<Figure> createFigures(FigureFactory factory, FigureType type, int count) {
        return Stream.generate(() -> factory.create(type)).limit(count);
    }

    private Random createRandom(Long seed) {
        return seed == null ? new Random() : new Random(seed);
    }
}
