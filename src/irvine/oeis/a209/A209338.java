package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209338 Number of n-bead necklaces labeled with numbers -2..2 allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A209338 extends LambdaSequence {

  /** Construct the sequence. */
  public A209338() {
    super(1, new TripleNecklaces(2, Rule.NO_CONSTANT, true)::count);
  }
}
