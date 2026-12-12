package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209065 Number of n-bead necklaces labeled with numbers -n..n not allowing reversal, with sum zero and avoiding the pattern z z+1 z+2.
 * @author Gregory Morse
 */
public class A209065 extends LambdaSequence {

  /** Construct the sequence. */
  public A209065() {
    super(1, n -> new TripleNecklaces(Math.toIntExact(n), Rule.NO_RISE, false).count(n));
  }
}
