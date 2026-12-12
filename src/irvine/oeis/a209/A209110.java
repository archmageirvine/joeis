package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209110 Number of n-bead necklaces labeled with numbers -3..3 not allowing reversal, with sum zero and avoiding the patterns z z+1 z+2 and z z-1 z-2.
 * @author Gregory Morse
 */
public class A209110 extends LambdaSequence {

  /** Construct the sequence. */
  public A209110() {
    super(1, new TripleNecklaces(3, Rule.NO_RUN, false)::count);
  }
}
