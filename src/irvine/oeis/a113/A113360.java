package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113360 Matrix cube of triangle A113340.
 * @author Gregory Morse
 */
public class A113360 extends Product {

  /** Construct the sequence. */
  public A113360() {
    super(new A113340(), new Product(new A113340(), new A113340()));
  }
}
