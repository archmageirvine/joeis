package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A349943 Number of ways to write n as a^4 + (b^4 + c^2 + d^2)/9, where a,b,c,d are nonnegative integers with c &lt;= d.
 * @author Gregory Morse
 */
public class A349943 extends Sequence0 {

  private final DirectSequence mTriples = DirectSequence.create(0, new SymmetricSumRepresentations(0, 2, Z::square, k -> k.pow(4)));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z count = Z.ZERO;
    for (long a = 0; a * a * a * a <= mN; ++a) {
      count = count.add(mTriples.a(Math.toIntExact(9 * (mN - a * a * a * a))));
    }
    return count;
  }
}
