package irvine.oeis.a113;

import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A113369 Triangle, read by rows, given by the product Q^2*P^-1, where the triangular matrices involved are P = A113340 and Q = A113350.
 * @author Gregory Morse
 */
public class A113369 extends Product {

  /** Construct the sequence. */
  public A113369() {
    super(new Product(new A113350(), new A113350()), new Inverse(new A113340()));
  }
}
