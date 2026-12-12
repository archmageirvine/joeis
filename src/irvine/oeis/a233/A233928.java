package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233928 T(n,k)=Number of (n+1)X(k+1) 0..4 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 8 and no adjacent elements equal.
 * @author Gregory Morse
 */
public class A233928 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233928() {
    super(1, 2, 2, 5, Rule.EDGE_ABS, true, 8);
  }
}
