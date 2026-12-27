package irvine.oeis.a178;

/**
 * A178798 Expansion of the polynomial x^36*(x^12-1)*(x^9+1)*(x^8-1)*(x^6-1)*(x^5-1)*(x^2-1) in increasing powers of x.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178798 extends A178779 {

  /** Construct the sequence. */
  public A178798() {
    super(36, 12, -9, 8, 6, 5, 2);
  }
}
