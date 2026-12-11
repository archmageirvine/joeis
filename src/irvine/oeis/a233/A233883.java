package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233883 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having the sum of the squares of all six edge and diagonal differences equal to 11 (11 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233883 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233883() {
    super(1, 2, 2, 3, Rule.ALL_SQUARE, false, 11);
  }
}
