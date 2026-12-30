package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A123895 Restricted growth string for the (decimal expansion of the) number n.
 * @author Gregory Morse
 */
public class A123895 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    final StringBuilder seen = new StringBuilder("0");
    final StringBuilder result = new StringBuilder();
    for (final char c : mN.toString().toCharArray()) {
      final int rank = seen.indexOf(String.valueOf(c));
      result.append(rank < 0 ? seen.length() : rank);
      if (rank < 0) {
        seen.append(c);
      }
    }
    return new Z(result.toString());
  }
}
