package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;

/**
 * A235849 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the upper median unequal to the lower median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A235849 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A235849() {
    super(1, 2, 2, 4, Rule.EQUAL_MEDIANS, false, true, 0);
  }
}
