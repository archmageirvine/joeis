package irvine.oeis.a330;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.triangle.LambdaTable;

/**
 * A330341 Triangle read by rows: T(n,k) is the number of n-bead bracelets using exactly k colors with no adjacent beads having the same color.
 * @author Gregory Morse
 */
public class A330341 extends LambdaTable {

  /** Construct the sequence. */
  public A330341() {
    super(1, 1, n -> new Integer[] {1, n}, ColoredNecklaceCounts::properUsingAll);
  }
}
