package irvine.oeis.a217;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a001.A001349;
import irvine.oeis.a331.A331123;

/**
 * A217955 Triangular array read by rows.  T(n,k) is the number of unlabeled graphs on n nodes that have exactly k distinct components (n &gt;= 1).
 * @author Gregory Morse
 */
public class A217955 extends A331123 {

  /** Construct the sequence. */
  public A217955() {
    super(1, new A001349());
  }

  @Override
  protected Z ways(final Z types, final int m, final int k) {
    return m == k ? Binomial.binomial(types, m) : Z.ZERO;
  }
}
