package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209481 Number of n-bead necklaces labeled with numbers -4..4 allowing reversal, with sum zero and avoiding the patterns z z+1 z+2 and z z-1 z-2.
 * @author Gregory Morse
 */
public class A209481 extends LambdaSequence {

  /** Construct the sequence. */
  public A209481() {
    super(1, new TripleNecklaces(4, Rule.NO_RUN, true)::count);
  }
}
