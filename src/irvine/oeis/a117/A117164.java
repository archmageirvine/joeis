package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117164 Column 3 of triangle A117162; equals the Moebius transform of A117163 (column 2 of A117162) preceded by a zero.
 * @author Gregory Morse
 */
public class A117164 extends Sequence1 {

  private final A117162 mTriangle = new A117162();
  private int mN = 0;

  @Override
  public Z next() {
    return mTriangle.a(++mN, 3);
  }
}
