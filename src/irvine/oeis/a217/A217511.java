package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a004.A004012;
import irvine.oeis.a005.A005873;

/**
 * A217511 Theta series of hexagonal diamond or Lonsdaleite net with respect to an atom.
 * @author Sean A. Irvine
 */
public class A217511 extends A005873 {

  private final Sequence mA = new A004012();
  private long mN = -1;

  @Override
  public Z next() {
    return super.next().add((++mN & 7) == 0 ? mA.next() : Z.ZERO);
  }
}
