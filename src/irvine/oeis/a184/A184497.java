package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A184497 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock sum greater than 4.
 * @author Gregory Morse
 */
public class A184497 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A184497() {
    super(1, 2, 2, 3, Rule.SUM_GT, false, 4);
  }
}
