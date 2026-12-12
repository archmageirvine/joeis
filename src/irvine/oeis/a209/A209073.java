package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209073 T(n,k) = number of n-bead necklaces labeled with numbers -k..k not allowing reversal, with sum zero and avoiding the pattern z z+1 z+2.
 * @author Gregory Morse
 */
public class A209073 extends LambdaArray {

  /** Construct the sequence. */
  public A209073() {
    super(1, 1, 1, -1, TripleNecklaces.array(Rule.NO_RISE, false));
  }
}
