package irvine.oeis.a208;

import irvine.math.group.TripleNecklaces;
import irvine.math.group.TripleNecklaces.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208970 T(n,k) is the number of n-bead necklaces labeled with numbers -k..k allowing reversal, with sum zero and first and second differences in -k..k.
 * @author Gregory Morse
 */
public class A208970 extends LambdaArray {

  /** Construct the sequence. */
  public A208970() {
    super(1, 1, 1, -1, TripleNecklaces.array(Rule.SECOND, true));
  }
}
