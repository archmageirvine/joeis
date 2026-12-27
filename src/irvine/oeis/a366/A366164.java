package irvine.oeis.a366;

import irvine.math.cr.CR;

/**
 * A366164 Decimal expansion of the absolute value of the imaginary part of the larger pair of the 4 complex roots of x^4 + x^2 + x + 1 = 0.
 * @author Gregory Morse
 */
public class A366164 extends A366163 {

  /** Construct the sequence. */
  public A366164() {
    super(1, CR.ONE, CR.valueOf(1.25));
  }
}
