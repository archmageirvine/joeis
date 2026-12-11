package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209069 Number of n-bead necklaces labeled with numbers -4..4 not allowing reversal, with sum zero and avoiding the pattern z z+1 z+2.
 * @author Gregory Morse
 */
public class A209069 extends LambdaSequence {

  /** Construct the sequence. */
  public A209069() {
    super(1, new TripleNecklaces(4, Rule.NO_RISE, false)::count);
  }
}
