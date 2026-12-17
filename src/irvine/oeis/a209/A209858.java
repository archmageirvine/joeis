package irvine.oeis.a209;

import irvine.oeis.array.QuarterBlockArray;

/**
 * A209858 T(n,k)=1/4 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having one or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209858 extends QuarterBlockArray {

  /** Construct the sequence. */
  public A209858() {
    super(4, Rule.DISTINCT_EDGE_DIFFERENCES, 1, 4);
  }
}
