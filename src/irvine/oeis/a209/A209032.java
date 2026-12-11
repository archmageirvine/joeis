package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209032 T(n,k) is the number of n-bead necklaces labeled with numbers -k..k allowing reversal, with sum zero and first differences in -k..k.
 * @author Gregory Morse
 */
public class A209032 extends LambdaArray {

  /** Construct the sequence. */
  public A209032() {
    super(1, 1, 1, -1, BoundedDifferenceNecklaces.array(true));
  }
}
