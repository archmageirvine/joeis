package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233724 T(n,k)=Number of (n+1)X(k+1) 0..7 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 26 (26 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233724 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233724() {
    super(1, 2, 2, 8, Rule.EDGE_SQUARE, false, 26);
  }
}
