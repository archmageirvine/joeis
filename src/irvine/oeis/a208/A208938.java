package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208938 Number of n-bead necklaces labeled with numbers -1..1 not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208938 extends LambdaSequence {

  /** Construct the sequence. */
  public A208938() {
    super(1, new TripleNecklaces(1, Rule.NO_CONSTANT, false)::count);
  }
}
