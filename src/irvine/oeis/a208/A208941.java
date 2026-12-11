package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208941 Number of n-bead necklaces labeled with numbers -4..4 not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208941 extends LambdaSequence {

  /** Construct the sequence. */
  public A208941() {
    super(1, new TripleNecklaces(4, Rule.NO_CONSTANT, false)::count);
  }
}
