package irvine.oeis.a203;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A203835 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having equal diagonal elements or equal antidiagonal elements.
 * @author Gregory Morse
 */
public class A203835 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A203835() {
    super(1, 2, 2, 3, Rule.EQUAL_DIAGONAL, false);
  }
}
