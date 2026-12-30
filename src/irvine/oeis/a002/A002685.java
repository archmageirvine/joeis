package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a328.A328884;

/**
 * A002685 Coefficients for numerical integration.
 * @author Gregory Morse
 */
public class A002685 extends Sequence1 {

  private final Sequence mDiagonal = new A328884().skip();
  private int mN = 0;

  @Override
  public Z next() {
    // Luke's original table uses seven times the reduced scale in row 7.
    final Z t = mDiagonal.next();
    return ++mN == 7 ? t.multiply(7) : t;
  }
}
