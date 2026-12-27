package irvine.oeis.a178;

/**
 * A178795 Expansion of the polynomial (x^15-1)*(x^12-1)*(x^10-1)*(x^9-1)*(x^7-1)*(x^6-1)*(x^4-1)*(x-1) in increasing powers of x.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178795 extends A178779 {

  /** Construct the sequence. */
  public A178795() {
    super(0, 15, 12, 10, 9, 7, 6, 4, 1);
  }
}
