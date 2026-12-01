package irvine.oeis.a113;

import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A113368 Triangle, read by rows, given by the product Q^-1*P^2, where the triangular matrices involved are P = A113340 and Q = A113350.
 * @author Gregory Morse
 */
public class A113368 extends Product {

  /** Construct the sequence. */
  public A113368() {
    super(new Inverse(new A113350()), new Product(new A113340(), new A113340()));
  }
}
