package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208993 T(n,k) is the number of n-bead necklaces labeled with numbers -k..k not allowing reversal, with sum zero and first differences in -k..k.
 * @author Gregory Morse
 */
public class A208993 extends LambdaArray {

  /** Construct the sequence. */
  public A208993() {
    super(1, 1, 1, -1, BoundedDifferenceNecklaces.array(false));
  }
}
