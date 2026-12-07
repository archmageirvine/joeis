package irvine.oeis.a203;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A203887 T(n,k)=Number of (n+1)X(k+1) 0..6 arrays with every 2X2 subblock having equal diagonal elements or equal antidiagonal elements.
 * @author Gregory Morse
 */
public class A203887 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A203887() {
    super(1, 2, 2, 7, Rule.EQUAL_DIAGONAL, false);
  }
}
