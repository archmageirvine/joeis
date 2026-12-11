package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209485 T(n,k) is the number of n-bead necklaces labeled with numbers -k..k allowing reversal, with sum zero and avoiding the patterns z z+1 z+2 and z z-1 z-2.
 * @author Gregory Morse
 */
public class A209485 extends LambdaArray {

  /** Construct the sequence. */
  public A209485() {
    super(1, 1, 1, -1, TripleNecklaces.array(Rule.NO_RUN, true));
  }
}
