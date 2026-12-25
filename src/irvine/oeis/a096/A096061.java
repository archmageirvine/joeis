package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A096061 a(n) = floor((Sum of the first n natural numbers)/(Sum of the first n terms of the harmonic series)).
 * @author Gregory Morse
 */
public class A096061 extends AbstractSequence {

  /** Construct the sequence. */
  public A096061() {
    super(1);
  }

  private long mN = 0;
  private Z mNumerator = Z.ZERO;
  private Z mDenominator = Z.ONE;

  @Override
  public Z next() {
    ++mN;
    // Keep an lcm denominator rather than reducing a large fraction each time.
    final long g = Functions.GCD.l(mDenominator.mod(mN), mN);
    final long scale = mN / g;
    mNumerator = mNumerator.multiply(scale).add(mDenominator.divide(g));
    mDenominator = mDenominator.multiply(scale);
    final Z triangular = Z.valueOf(mN).multiply(mN + 1).divide2();
    return triangular.multiply(mDenominator).divide(mNumerator);
  }
}
