package irvine.oeis.a209;

import irvine.oeis.array.QuarterBlockArray;

/**
 * A209716 T(n,k)=1/4 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209716 extends QuarterBlockArray {

  /** Construct the sequence. */
  public A209716() {
    super(4, Rule.DISTINCT_EDGE_DIFFERENCES, 4);
  }
}
