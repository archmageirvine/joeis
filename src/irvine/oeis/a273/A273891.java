package irvine.oeis.a273;

import irvine.math.group.ColoredNecklaceCounts;
import irvine.oeis.triangle.LambdaTable;

/**
 * A273891 Triangle read by rows: T(n,k) is the number of n-bead bracelets with exactly k different colored beads.
 * @author Gregory Morse
 */
public class A273891 extends LambdaTable {

  /** Construct the sequence. */
  public A273891() {
    super(1, 1, n -> new Integer[] {1, n}, ColoredNecklaceCounts::usingAll);
  }
}
