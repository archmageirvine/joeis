package irvine.oeis.a296;

import irvine.math.group.SubspaceDecompositions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A296605 Rectangle read by rows: T(n,k) is the number of n X n diagonalizable matrices over GF(3) that have exactly k distinct eigenvalues, n &gt;= 0, 0 &lt;= k &lt;= 3.
 * @author Gregory Morse
 */
public class A296605 extends Sequence0 {

  private final SubspaceDecompositions mDecompositions = new SubspaceDecompositions(3);
  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > 3) {
      ++mN;
      mK = 0;
    }
    return Binomial.binomial(3, mK).multiply(mDecompositions.count(mN, mK, true));
  }
}
