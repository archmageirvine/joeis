package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209342 Number of n-bead necklaces labeled with numbers -6..6 allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A209342 extends LambdaSequence {

  /** Construct the sequence. */
  public A209342() {
    super(1, new TripleNecklaces(6, Rule.NO_CONSTANT, true)::count);
  }
}
