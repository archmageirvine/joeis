package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113365 Matrix cube of triangle A113350.
 * @author Gregory Morse
 */
public class A113365 extends Product {

  /** Construct the sequence. */
  public A113365() {
    super(new A113350(), new Product(new A113350(), new A113350()));
  }
}
