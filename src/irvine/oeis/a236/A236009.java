package irvine.oeis.a236;

import irvine.oeis.BlockConstraintArray;

/**
 * A236009 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the minimum plus the maximum equal to the lower median plus the upper median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236009 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A236009() {
    super(1, 2, 2, 4, Rule.BALANCED_EXTREMES, false, false);
  }
}
