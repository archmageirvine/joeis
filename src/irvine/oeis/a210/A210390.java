package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray;

/**
 * A210390 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having one, two or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210390 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A210390() {
    super(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 1, 2, 3);
  }
}
