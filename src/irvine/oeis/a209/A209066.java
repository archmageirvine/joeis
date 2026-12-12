package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209066 Number of n-bead necklaces labeled with numbers -1..1 not allowing reversal, with sum zero and avoiding the pattern z z+1 z+2.
 * @author Gregory Morse
 */
public class A209066 extends LambdaSequence {

  /** Construct the sequence. */
  public A209066() {
    super(1, new TripleNecklaces(1, Rule.NO_RISE, false)::count);
  }
}
