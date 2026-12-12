package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209336 Number of n-bead necklaces labeled with numbers -n..n allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A209336 extends LambdaSequence {

  /** Construct the sequence. */
  public A209336() {
    super(1, n -> new TripleNecklaces(Math.toIntExact(n), Rule.NO_CONSTANT, true).count(n));
  }
}
