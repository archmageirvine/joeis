package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;

/**
 * A235856 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the upper median equal to the lower median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A235856 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A235856() {
    super(1, 2, 2, 4, Rule.EQUAL_MEDIANS, false, true, 1);
  }
}
