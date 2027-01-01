package irvine.oeis.a230;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A230103 Number of m such that m + (product of digits of m) equals n.
 * @author Gregory Morse
 */
public class A230103 extends Sequence0 {

  private final A230099 mSeq = new A230099();
  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    // A230099(m) >= m, so the count at n is complete after processing m = n.
    mN = mN.add(1);
    mCounts.merge(mSeq.next(), Z.ONE, Z::add);
    final Z count = mCounts.remove(mN);
    return count == null ? Z.ZERO : count;
  }
}
