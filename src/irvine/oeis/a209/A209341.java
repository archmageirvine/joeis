package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209341 Number of n-bead necklaces labeled with numbers -5..5 allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A209341 extends LambdaSequence {

  /** Construct the sequence. */
  public A209341() {
    super(1, new TripleNecklaces(5, Rule.NO_CONSTANT, true)::count);
  }
}
