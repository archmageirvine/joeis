package irvine.oeis.a255;

import irvine.oeis.triangle.Transpose;

/**
 * A255557 Square array A(row,col): A(1,1) = 1, A(1,col) = A055938(col-1), and for row &gt; 1: A(row,col) = A005187(1+A(row-1,col)).
 * @author Gregory Morse
 */
public class A255557 extends Transpose {

  /** Construct the sequence. */
  public A255557() {
    super(1, new A255555());
  }
}
