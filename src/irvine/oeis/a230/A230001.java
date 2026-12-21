package irvine.oeis.a230;

/**
 * A230001 Triangular array read by rows: row n shows the coefficients of the polynomial v(n) = d(0) + d(1)*x + ... + d(k)*x^k which is the denominator of the n-th convergent of the continued fraction [1, 1/x, 1/x^2, ... ,1/x^n].
 * @author Gregory Morse
 */
public class A230001 extends A230000 {

  /** Construct the sequence. */
  public A230001() {
    super(false);
  }
}
