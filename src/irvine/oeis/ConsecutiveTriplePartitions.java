package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts set partitions by the number of consecutive triples contained in individual blocks.
 * @author Gregory Morse
 */
public class ConsecutiveTriplePartitions extends AbstractSequence {

  private final int mTriples;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset size of the first set
   * @param triples required number of consecutive triples
   */
  protected ConsecutiveTriplePartitions(final int offset, final int triples) {
    super(offset);
    mN = offset - 1;
    mTriples = triples;
  }

  @Override
  public Z next() {
    ++mN;
    Z result = Z.ZERO;
    for (int runs = 1; runs <= mN - mTriples; ++runs) {
      Z compositions = Z.ZERO;
      for (int longRuns = 1; longRuns <= Math.min(runs, mTriples); ++longRuns) {
        final int twos = mN - runs - longRuns - mTriples;
        if (twos >= 0 && twos <= runs - longRuns) {
          compositions = compositions.add(Binomial.binomial(runs, longRuns)
            .multiply(Binomial.binomial(mTriples - 1, longRuns - 1))
            .multiply(Binomial.binomial(runs - longRuns, twos)));
        }
      }
      if (!compositions.isZero()) {
        // Contract each maximal run to a vertex. Adjacent runs must have
        // distinct blocks. The path has q*(q-1)^(runs-1) colorings with q
        // available colors; the Poisson(1) average is Bell(runs-1).
        result = result.add(compositions.multiply(Functions.BELL.z(runs - 1)));
      }
    }
    return result;
  }
}
