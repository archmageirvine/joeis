package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113345 Matrix square of triangle A113340.
 * @author Gregory Morse
 */
public class A113345 extends Product {

  /** Construct the sequence. */
  public A113345() {
    super(new A113340(), new A113340());
  }
}
