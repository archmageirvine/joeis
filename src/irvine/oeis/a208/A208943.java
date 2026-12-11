package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208943 Number of n-bead necklaces labeled with numbers -6..6 not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208943 extends LambdaSequence {

  /** Construct the sequence. */
  public A208943() {
    super(1, new TripleNecklaces(6, Rule.NO_CONSTANT, false)::count);
  }
}
