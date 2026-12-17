package irvine.oeis.a210;

import irvine.oeis.array.QuarterBlockArray;

/**
 * A210156 T(n,k)=1/4 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having one, three or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210156 extends QuarterBlockArray {

  /** Construct the sequence. */
  public A210156() {
    super(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 3, 4);
  }
}
