package irvine.oeis.a276;

import irvine.oeis.triangle.Transpose;

/**
 * A276941 Square array A(row,col): A(1,col) = A276937(col), and for row &gt; 1, A(row,col) = A003961(A(row-1,col)), read by descending antidiagonals: A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A276941 extends Transpose {

  /** Construct the sequence. */
  public A276941() {
    super(2, new A276942());
  }
}
