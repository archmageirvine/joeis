package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208942 Number of n-bead necklaces labeled with numbers -5..5 not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208942 extends LambdaSequence {

  /** Construct the sequence. */
  public A208942() {
    super(1, new TripleNecklaces(5, Rule.NO_CONSTANT, false)::count);
  }
}
