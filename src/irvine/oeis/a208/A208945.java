package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208945 T(n,k) = number of n-bead necklaces labeled with numbers -k..k not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208945 extends LambdaArray {

  /** Construct the sequence. */
  public A208945() {
    super(1, 1, 1, -1, TripleNecklaces.array(Rule.NO_CONSTANT, false));
  }
}
