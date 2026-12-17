package irvine.oeis.a209;

import irvine.oeis.array.QuarterBlockArray;

/**
 * A209736 T(n,k)=1/4 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having distinct edge sums.
 * @author Gregory Morse
 */
public class A209736 extends QuarterBlockArray {

  /** Construct the sequence. */
  public A209736() {
    super(4, Rule.DISTINCT_EDGE_SUMS, 4);
  }
}
