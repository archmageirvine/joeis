package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;

/**
 * A209960 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having one, three or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209960 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A209960() {
    super(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 1, 3, 4);
  }
}
