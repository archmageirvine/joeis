package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001317;

/**
 * A099885 Central terms of the rows of the XOR difference triangle of the powers of 2 (A099884) so that a(n) = A099884(n, floor(n/2)).
 * A099884(n, floor(n/2)).
 * @author Gregory Morse
 */
public class A099885 extends Sequence0 {

  /** Construct the sequence. */
  public A099885() {
    super();
  }

  private final A001317 mPascal = new A001317();
  private Z mA;
  private long mN = -1;

  @Override
  public Z next() {
    if ((++mN & 1) == 0) {
      mA = mPascal.next();
    }
    return mA.shiftLeft((mN + 1) / 2);
  }
}
