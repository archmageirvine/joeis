package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113378 Triangle, read by rows, equal to the matrix cube of A113370.
 * @author Gregory Morse
 */
public class A113378 extends Product {

  /** Construct the sequence. */
  public A113378() {
    super(new A113370(), new Product(new A113370(), new A113370()));
  }
}
