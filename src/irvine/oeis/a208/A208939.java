package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208939 Number of n-bead necklaces labeled with numbers -2..2 not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208939 extends LambdaSequence {

  /** Construct the sequence. */
  public A208939() {
    super(1, new TripleNecklaces(2, Rule.NO_CONSTANT, false)::count);
  }
}
