package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A208937 Number of n-bead necklaces labeled with numbers -n..n not allowing reversal, with sum zero with no three beads in a row equal.
 * @author Gregory Morse
 */
public class A208937 extends LambdaSequence {

  /** Construct the sequence. */
  public A208937() {
    super(1, n -> new TripleNecklaces(Math.toIntExact(n), Rule.NO_CONSTANT, false).count(n));
  }
}
