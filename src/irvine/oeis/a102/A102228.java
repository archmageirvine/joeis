package irvine.oeis.a102;

import irvine.oeis.triangle.Product;

/**
 * A102228 Triangular matrix, read by rows, equal to the matrix square of A102225, such that the first differences of row k forms row (k+1) of A102225.
 * @author Gregory Morse
 */
public class A102228 extends Product {

  /** Construct the sequence. */
  public A102228() {
    super(0, new A102225(), new A102225());
  }
}
