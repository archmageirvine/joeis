package irvine.oeis.a236;

import irvine.oeis.BlockConstraintArray;

/**
 * A236278 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the upper median unequal to the lower median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236278 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A236278() {
    super(1, 2, 2, 3, Rule.EQUAL_MEDIANS, false, true, 0);
  }
}
