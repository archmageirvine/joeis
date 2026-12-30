package irvine.oeis.a160;

import java.util.LinkedHashMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A160265 Each of the numbers describes the previous number, and is described by the next number.
 * @author Gregory Morse
 */
public class A160265 extends Sequence1 {

  private String mTerm = "1";

  @Override
  public Z next() {
    final Z res = new Z(mTerm);
    final LinkedHashMap<Character, Integer> counts = new LinkedHashMap<>();
    for (final char c : mTerm.toCharArray()) {
      counts.merge(c, 1, Integer::sum);
    }
    final StringBuilder sb = new StringBuilder();
    counts.forEach((d, n) -> sb.append(d).append(n));
    mTerm = sb.toString();
    return res;
  }
}
