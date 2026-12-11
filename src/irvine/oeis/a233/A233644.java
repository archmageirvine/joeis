package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233644 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 2 (2 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233644 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233644() {
    super(1, 2, 2, 3, Rule.EDGE_SQUARE, false, 2);
  }
}
