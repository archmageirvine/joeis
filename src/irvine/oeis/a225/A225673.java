package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.HashMap;
import java.util.Map;

/**
 * A225673 Number of integers whose sum of substrings = n.
 * @author Gregory Morse
 */
public class A225673 extends Sequence1 {

  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mN = Z.ZERO;

  private static Z substringSum(final Z n) {
    final String s = n.toString();
    Z total = Z.ZERO;
    Z ending = Z.ZERO;
    for (int k = 0; k < s.length(); ++k) {
      ending = ending.multiply(10).add(Z.valueOf(s.charAt(k) - '0').multiply(k + 1));
      total = total.add(ending);
    }
    return total.subtract(n);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    // The sum of proper substrings is at least the prefix obtained by dropping the last digit.
    final Z start = mN.multiply(10);
    for (int d = 0; d < 10; ++d) {
      mCounts.merge(substringSum(start.add(d)), Z.ONE, Z::add);
    }
    final Z count = mCounts.remove(mN);
    return count == null ? Z.ZERO : count;
  }

  /** Construct the sequence. */
  public A225673() {
    super();
  }
}
