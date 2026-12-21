package irvine.oeis.a325;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A325002 Triangle read by rows: T(n,k) is the number of oriented colorings of the facets (or vertices) of a regular n-dimensional simplex using exactly k colors.
 * @author Gregory Morse
 */
public class A325002 extends LambdaTable {

  /** Construct the sequence. */
  public A325002() {
    super(1, 1, n -> new Integer[] {1, n + 1}, (n, k) -> k == n + 1 ? Z.TWO : Binomial.binomial(n.longValue(), k - 1));
  }
}
