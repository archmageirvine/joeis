package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A184773 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock singular.
 * @author Gregory Morse
 */
public class A184773 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A184773() {
    super(1, 2, 2, 4, Rule.SINGULAR, false);
  }
}
