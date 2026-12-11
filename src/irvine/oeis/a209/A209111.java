package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209111 Number of n-bead necklaces labeled with numbers -4..4 not allowing reversal, with sum zero and avoiding the patterns z z+1 z+2 and z z-1 z-2.
 * @author Gregory Morse
 */
public class A209111 extends LambdaSequence {

  /** Construct the sequence. */
  public A209111() {
    super(1, new TripleNecklaces(4, Rule.NO_RUN, false)::count);
  }
}
