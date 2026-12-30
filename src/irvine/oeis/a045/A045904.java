package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a044.A044045;

/**
 * A045904 Nonisomorphic catacondensed monoheptafusenes (see reference for precise definition).
 * @author Gregory Morse
 */
public class A045904 extends Sequence0 {

  private final Sequence mTotal = new A045906();
  private final Sequence mOne = new A044045();
  private final Sequence mTwo = new A045903();
  private final Sequence mFour = new A045905();
  private int mN = -1;

  @Override
  public Z next() {
    // At n = 0 the total includes the bare core.
    final Z t = mTotal.next().subtract(mOne.next()).subtract(mTwo.next()).subtract(mFour.next());
    return ++mN == 0 ? Z.ZERO : t;
  }
}
