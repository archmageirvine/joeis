package irvine.oeis.base;

import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * Counts Dyck paths of semilength n with a prescribed number of occurrences
 * of the binary step pattern of k, by antidiagonals.
 * @author Gregory Morse
 */
public class DyckPathPatternArray extends AntidiagonalSequence {

  /**
   * Construct the sequence.
   * @param occurrences prescribed number of occurrences
   */
  protected DyckPathPatternArray(final int occurrences) {
    super(new Counts(occurrences));
  }

  private static final class Counts extends MemoryFunctionInt2<Z> {
    private final int mOccurrences;
    private final Map<Integer, DyckPathPattern> mCounters = new HashMap<>();

    private Counts(final int occurrences) {
      mOccurrences = occurrences;
    }

    @Override
    protected Z compute(final int n, final int k) {
      return mCounters.computeIfAbsent(k, i -> new DyckPathPattern(Integer.toBinaryString(i), mOccurrences)).count(n, mOccurrences);
    }
  }
}
