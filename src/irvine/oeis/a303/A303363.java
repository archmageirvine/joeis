package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303363 Number of ways to write n as a*(a+1)/2 + b*(b+1)/2 + 2^c + 2^d, where a,b,c,d are nonnegative integers with a &lt;= b, c &lt;= d and 2|c.
 * @author Gregory Morse
 */
public class A303363 extends Sequence1 {

  private final DirectSequence mPairs = DirectSequence.create(new SymmetricSumRepresentations(0, 2, k -> k.multiply(k.add(1)).divide2()));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z count = Z.ZERO;
    for (long u = 1; 2 * u <= mN; u *= 4) {
      for (long v = u; u + v <= mN; v *= 2) {
        count = count.add(mPairs.a(mN - (int) (u + v)));
      }
    }
    return count;
  }
}
