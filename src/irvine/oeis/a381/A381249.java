package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A381249 Indices of records in k/A001414(k), k&gt;=2.
 * @author Gregory Morse
 */
public class A381249 extends Sequence1 {

  private Q mRecord = Q.ZERO;
  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Q t = new Q(mN, Functions.SOPFR.l(mN));
      if (t.compareTo(mRecord) > 0) {
        mRecord = t;
        return Z.valueOf(mN);
      }
    }
  }
}
