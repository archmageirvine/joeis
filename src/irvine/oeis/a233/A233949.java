package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233949 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 4.
 * @author Gregory Morse
 */
public class A233949 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233949() {
    super(1, 2, 2, 3, Rule.EDGE_ABS, false, 4);
  }
}
