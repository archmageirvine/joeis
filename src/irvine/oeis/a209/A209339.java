package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209339 Number of n-bead necklaces labeled with numbers -3..3 allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A209339 extends LambdaSequence {

  /** Construct the sequence. */
  public A209339() {
    super(1, new TripleNecklaces(3, Rule.NO_CONSTANT, true)::count);
  }
}
