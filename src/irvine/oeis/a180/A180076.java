package irvine.oeis.a180;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A180076 a(n+1) = if it exists, smallest number not occurring earlier that is contained in binary representation of a(n), otherwise: a(n+1) = 3*a(n)+1; a(0) = 0.
 * @author Gregory Morse
 */
public class A180076 extends Sequence0 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mA;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.ZERO;
    } else {
      final String bits = mA.toString(2);
      Z least = null;
      for (int i = 0; i < bits.length(); ++i) {
        if (bits.charAt(i) == '1') {
          Z part = Z.ZERO;
          for (int j = i; j < bits.length(); ++j) {
            part = part.multiply2().add(bits.charAt(j) - '0');
            if (least != null && part.compareTo(least) >= 0) {
              break;
            }
            if (!mSeen.contains(part)) {
              least = part;
              break;
            }
          }
        }
      }
      mA = least == null ? mA.multiply(3).add(1) : least;
    }
    mSeen.add(mA);
    return mA;
  }
}
