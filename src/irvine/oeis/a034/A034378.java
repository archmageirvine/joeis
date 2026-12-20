package irvine.oeis.a034;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A034378 Squares and omitting some digit gives another number in this list.
 * @author Sean A. Irvine
 */
public class A034378 extends Sequence0 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private Z mN = Z.NEG_ONE;

  private boolean isDropSquare(final Z square) {
    final String s = square.toString();
    if (s.length() == 1) {
      return true;
    }
    for (int k = 0; k < s.length(); ++k) {
      if (mSeen.contains(new Z(s.substring(0, k) + s.substring(k + 1)))) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    Z square;
    do {
      mN = mN.add(1);
      square = mN.square();
    } while (!isDropSquare(square));
    mSeen.add(square);
    return square;
  }
}
