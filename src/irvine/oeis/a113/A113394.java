package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113394 Triangle, read by rows, equal to the matrix cube of triangle A113389.
 * @author Gregory Morse
 */
public class A113394 extends Product {

  /** Construct the sequence. */
  public A113394() {
    super(new A113389(), new Product(new A113389(), new A113389()));
  }
}
