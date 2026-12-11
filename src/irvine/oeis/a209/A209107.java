package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209107 Number of n-bead necklaces labeled with numbers -n..n not allowing reversal, with sum zero and avoiding the patterns z z+1 z+2 and z z-1 z-2.
 * @author Gregory Morse
 */
public class A209107 extends LambdaSequence {

  /** Construct the sequence. */
  public A209107() {
    super(1, n -> new TripleNecklaces(Math.toIntExact(n), Rule.NO_RUN, false).count(n));
  }
}
