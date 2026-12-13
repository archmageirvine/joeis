package irvine.oeis.a362;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A362611 Number of modes in the prime factorization of n.
 * @author Gregory Morse
 */
public class A362611 extends Sequence1 {

  private final boolean mMinimum;
  private long mN = 0;

  /** Construct the sequence. */
  public A362611() {
    this(false);
  }

  /**
   * Choose which extreme multiplicity to count.
   * @param minimum whether to count the least rather than the greatest multiplicity
   */
  protected A362611(final boolean minimum) {
    mMinimum = minimum;
  }

  /**
   * Count prime factors with the requested multiplicity.
   * @param fs factorization
   * @return count
   */
  protected int count(final FactorSequence fs) {
    final int exponent = mMinimum ? fs.minExponent() : fs.maxExponent();
    int count = 0;
    for (final Z p : fs.toZArray()) {
      if (fs.getExponent(p) == exponent) {
        ++count;
      }
    }
    return count;
  }

  @Override
  public Z next() {
    return Z.valueOf(count(Jaguar.factor(++mN)));
  }
}
