package irvine.oeis.base;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Stream the fixed point of a nonerasing morphism prolongable on one symbol.
 * If the image of the symbol is the symbol followed by U, the word is that
 * symbol followed by U, f(U), f(f(U)), and so on.
 * @author Gregory Morse
 */
public class ProlongableMorphismSequence extends AbstractSequence {

  private static final class Frame {

    private final Iterator<Z> mSymbols;
    private final long mIterations;

    private Frame(final List<Z> symbols, final long iterations) {
      mSymbols = symbols.iterator();
      mIterations = iterations;
    }
  }

  private final Z mSeed;
  private final Function<Z, List<Z>> mMorphism;
  private final List<Z> mSuffix;
  private final Deque<Frame> mFrames = new ArrayDeque<>();
  private long mIterations = -1;

  /**
   * Construct the fixed point.
   * @param offset sequence offset
   * @param seed initial symbol
   * @param morphism nonerasing morphism whose image of the seed starts with the seed and has length at least two
   */
  protected ProlongableMorphismSequence(final int offset, final Z seed, final Function<Z, List<Z>> morphism) {
    super(offset);
    mSeed = seed;
    mMorphism = morphism;
    final List<Z> image = morphism.apply(seed);
    if (image.size() < 2 || !seed.equals(image.get(0))) {
      throw new IllegalArgumentException("The morphism must be prolongable on the seed");
    }
    mSuffix = List.copyOf(image.subList(1, image.size()));
  }

  /**
   * Construct a morphism on an interval of single-digit symbols.
   * @param first least symbol in the alphabet
   * @param words images of the symbols in order
   * @return the morphism
   */
  protected static Function<Z, List<Z>> digitImages(final int first, final String... words) {
    final List<List<Z>> images = new ArrayList<>(words.length);
    for (final String word : words) {
      final List<Z> symbols = new ArrayList<>(word.length());
      for (int k = 0; k < word.length(); ++k) {
        final int digit = word.charAt(k) - '0';
        if (digit < first || digit >= first + words.length) {
          throw new IllegalArgumentException("Symbol outside the alphabet");
        }
        symbols.add(Z.valueOf(digit));
      }
      if (symbols.isEmpty()) {
        throw new IllegalArgumentException("Empty morphism image");
      }
      images.add(symbols);
    }
    return symbol -> images.get(symbol.intValueExact() - first);
  }

  @Override
  public Z next() {
    if (mIterations < 0) {
      mIterations = 0;
      return mSeed;
    }
    while (true) {
      if (mFrames.isEmpty()) {
        mFrames.push(new Frame(mSuffix, mIterations++));
      }
      final Frame frame = mFrames.peek();
      if (!frame.mSymbols.hasNext()) {
        mFrames.pop();
      } else {
        final Z symbol = frame.mSymbols.next();
        if (frame.mIterations == 0) {
          return symbol;
        }
        final List<Z> image = mMorphism.apply(symbol);
        if (image.isEmpty()) {
          throw new IllegalArgumentException("Empty morphism image");
        }
        mFrames.push(new Frame(image, frame.mIterations - 1));
      }
    }
  }
}
