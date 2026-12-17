package irvine.oeis.a210;

import irvine.oeis.array.QuarterBlockArray;

/**
 * A210077 T(n,k)=1/4 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having one or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210077 extends QuarterBlockArray {

  /** Construct the sequence. */
  public A210077() {
    super(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 3);
  }
}
