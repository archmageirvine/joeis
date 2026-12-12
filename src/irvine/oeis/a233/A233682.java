package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233682 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 6 (6 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233682 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233682() {
    super(1, 2, 2, 4, Rule.EDGE_SQUARE, false, 6);
  }
}
