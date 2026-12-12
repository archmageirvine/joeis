package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233859 T(n,k)=Number of (n+1)X(k+1) 0..7 arrays with every 2X2 subblock having the sum of the squares of all six edge and diagonal differences equal to 59 (59 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233859 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233859() {
    super(1, 2, 2, 8, Rule.ALL_SQUARE, false, 59);
  }
}
