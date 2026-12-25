package irvine.oeis.a257;

import irvine.oeis.triangle.Transpose;

/**
 * A257503 Square array A(row,col) read by antidiagonals: A(1,col) = A256450(col-1), and for row &gt; 1, A(row,col) = A255411(A(row-1,col)); Dispersion of factorial base shift A255411 (array transposed).
 * @author Gregory Morse
 */
public class A257503 extends Transpose {

  /** Construct the sequence. */
  public A257503() {
    super(1, new A257505());
  }
}
