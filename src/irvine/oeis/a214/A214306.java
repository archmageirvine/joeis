package irvine.oeis.a214;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTable;

/**
 * A214306 Triangle with entry a(n,m) giving the total number of bracelets of n beads (D_n symmetry) with n colors available for each bead, but only m distinct colors present, with m from {1, 2, ..., n} and n &gt;= 1.
 * @author Gregory Morse
 */
public class A214306 extends LambdaTable {

  /** Construct the sequence. */
  public A214306() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> ColoredNecklaceCounts.usingAll(n, k)
            .multiply(Binomial.binomial(n, k)));
  }
}
