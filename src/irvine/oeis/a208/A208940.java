package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208940 Number of n-bead necklaces labeled with numbers -3..3 not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208940 extends LambdaSequence {

  /** Construct the sequence. */
  public A208940() {
    super(1, new TripleNecklaces(3, Rule.NO_CONSTANT, false)::count);
  }
}
