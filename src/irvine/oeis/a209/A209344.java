package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209344 T(n,k) is the number of n-bead necklaces labeled with numbers -k..k allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A209344 extends LambdaArray {

  /** Construct the sequence. */
  public A209344() {
    super(1, 1, 1, -1, TripleNecklaces.array(Rule.NO_CONSTANT, true));
  }
}
