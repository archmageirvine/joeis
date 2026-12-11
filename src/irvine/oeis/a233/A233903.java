package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233903 T(n,k)=Number of (n+1)X(k+1) 0..6 arrays with every 2X2 subblock having the sum of the squares of all six edge and diagonal differences equal to 35 (35 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233903 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233903() {
    super(1, 2, 2, 7, Rule.ALL_SQUARE, false, 35);
  }
}
