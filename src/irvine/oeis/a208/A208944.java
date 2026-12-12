package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208944 Number of n-bead necklaces labeled with numbers -7..7 not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208944 extends LambdaSequence {

  /** Construct the sequence. */
  public A208944() {
    super(1, new TripleNecklaces(7, Rule.NO_CONSTANT, false)::count);
  }
}
