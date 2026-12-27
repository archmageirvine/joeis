package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117163 Column 2 of triangle A117162; equals the Moebius transform of A008683 (column 1 of A117162) preceded by a zero.
 * @author Gregory Morse
 */
public class A117163 extends Sequence1 {

  private final A117162 mTriangle = new A117162();
  private int mN = 0;

  @Override
  public Z next() {
    return mTriangle.a(++mN, 2);
  }
}
