package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233980 T(n,k)=Number of (n+1)X(k+1) 0..6 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 13 (13 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233980 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233980() {
    super(1, 2, 2, 7, Rule.ALL_ABS, false, 13);
  }
}
