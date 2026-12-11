package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209340 Number of n-bead necklaces labeled with numbers -4..4 allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A209340 extends LambdaSequence {

  /** Construct the sequence. */
  public A209340() {
    super(1, new TripleNecklaces(4, Rule.NO_CONSTANT, true)::count);
  }
}
