package irvine.oeis.a141;

import irvine.oeis.triangle.Product;

/**
 * A141715 Matrix square of triangle T = A141712, where the n-th diagonal of T equals the BINOMIAL transform of the (n-1)-th diagonal of T^2.
 * @author Gregory Morse
 */
public class A141715 extends Product {

  /** Construct the sequence. */
  public A141715() {
    super(0, new A141712(), new A141712());
  }
}
