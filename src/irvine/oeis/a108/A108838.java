package irvine.oeis.a108;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTable;

/**
 * A108838 Triangle of Dyck paths counted by number of long interior inclines.
 * @author Gregory Morse
 */
public class A108838 extends LambdaTable {

  /** Construct the sequence. */
  public A108838() {
    super(2, 2, n -> new Integer[] {0, n - 2},
      (n, k) -> Binomial.binomial(n + 1, k + 2).multiply(Binomial.binomial(n - 2, k)).multiply2().divide(n + 1));
  }
}
