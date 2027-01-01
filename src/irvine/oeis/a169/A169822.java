package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.DivisorSumFilter;

/**
 * A169822 Numbers k such that A(k+1) = A(k) + 1, where A() = A005101() are the abundant numbers.
 * @author Gregory Morse
 */
public class A169822 extends DivisorSumFilter {

  private long mIndex = 0;

  /** Construct the sequence. */
  public A169822() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (sum > 2 * n) {
      ++mIndex;
      return sigma(1) > 2 * (n + 1);
    }
    return false;
  }

  @Override
  public Z next() {
    super.next();
    return Z.valueOf(mIndex);
  }
}
