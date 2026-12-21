package irvine.oeis.a325;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A325003 Triangle read by rows: T(n,k) is the number of achiral colorings of the facets (or vertices) of a regular n-dimensional simplex using exactly k colors.
 * @author Gregory Morse
 */
public class A325003 extends LambdaTable {

  /** Construct the sequence. */
  public A325003() {
    super(1, 1, n -> new Integer[] {1, n + 1}, (n, k) -> k == n + 1 ? Z.ZERO : Binomial.binomial(n.longValue(), k - 1));
  }
}
