package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A103489 Multiplicative suborder of 3 (mod n) = sord(3, n).
 * @author Gregory Morse
 */
public class A103489 extends Sequence0 {

  private final Z mBase;
  private long mN = -1;

  protected A103489(final int base) {
    mBase = Z.valueOf(base);
  }

  /** Construct the sequence. */
  public A103489() {
    this(3);
  }

  @Override
  public Z next() {
    if (++mN < 2 || Functions.GCD.l(mN, mBase.longValue()) != 1) {
      return Z.ZERO;
    }
    final Z n = Z.valueOf(mN);
    final Z order = Functions.ORDER.z(n, mBase);
    return order.isEven() && mBase.modPow(order.divide2(), n).equals(n.subtract(1)) ? order.divide2() : order;
  }
}
