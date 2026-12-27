package irvine.oeis.a178;

/**
 * A178781 Expansion of the polynomial (x^9-1)*(x^7-1)*(x^6-1)*(x^5-1)*(x^4-1)*(x^3-1)*(x-1) in increasing powers of x.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178781 extends A178779 {

  /** Construct the sequence. */
  public A178781() {
    super(0, 9, 7, 6, 5, 4, 3, 1);
  }
}
