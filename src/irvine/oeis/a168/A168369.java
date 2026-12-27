package irvine.oeis.a168;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A168369 a(n) = coefficient of x^n in the (2^n)-th power of 1 + Sum_{k&gt;=0} x^(2^k), n&gt;=0.
 * @author Gregory Morse
 */
public class A168369 extends Sequence0 {

  private final int mBase;
  private int mN = -1;

  protected A168369(final int base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A168369() {
    this(2);
  }

  // Choose the positions of the ones, then divide the remaining exponents by the base.
  private Z count(final Z slots, final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = n % mBase; k <= n; k += mBase) {
      sum = sum.add(Binomial.binomial(slots, k).multiply(count(slots.subtract(k), (n - k) / mBase)));
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    return count(Z.valueOf(mBase).pow(mN), mN);
  }
}
