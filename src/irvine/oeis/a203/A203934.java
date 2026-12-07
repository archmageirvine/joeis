package irvine.oeis.a203;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A203934 T(n,k)=Number of (n+1)X(k+1) 0..5 arrays with every 2X2 subblock having equal diagonal elements or equal antidiagonal elements.
 * @author Gregory Morse
 */
public class A203934 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A203934() {
    super(1, 2, 2, 6, Rule.EQUAL_DIAGONAL, false);
  }
}
