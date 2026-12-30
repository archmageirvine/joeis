package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.Conjectural;
import irvine.oeis.a000.A000396;

/**
 * A038362 Two different numbers a, b which satisfy sigma(a)=sigma(b)=(a+b)^3/(a^2+b^2) are called a rational amicable pair; sequence gives a numbers.
 * @author Gregory Morse
 */
public class A038362 extends A000396 implements Conjectural {

  // The known construction need not exhaust all rational amicable pairs.
  private static final long COMMON = 3L * 25 * 13 * 31 * 139 * 277 * 3877;
  private final long mFactor;

  protected A038362(final long factor) {
    mFactor = COMMON * factor;
  }

  /** Construct the sequence. */
  public A038362() {
    this(11 * 19);
  }

  @Override
  public Z next() {
    Z perfect;
    do {
      perfect = super.next();
    } while (!perfect.gcd(Z.valueOf(COMMON)).isOne());
    return perfect.multiply(mFactor);
  }
}
