package irvine.oeis.a209;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209007 T(n,k) = number of n-bead necklaces labeled with numbers -k..k not allowing reversal, with sum zero and first and second differences in -k..k.
 * @author Gregory Morse
 */
public class A209007 extends LambdaArray {

  /** Construct the sequence. */
  public A209007() {
    super(1, 1, 1, -1, TripleNecklaces.array(Rule.SECOND, false));
  }
}
