package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;

/**
 * A235902 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the minimum plus the maximum equal to the lower median plus the upper median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A235902 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A235902() {
    super(1, 2, 2, 3, Rule.BALANCED_EXTREMES, false, false);
  }
}
