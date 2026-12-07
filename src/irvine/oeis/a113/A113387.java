package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113387 Triangle, read by rows, equal to the matrix cube of A113381.
 * @author Gregory Morse
 */
public class A113387 extends Product {

  /** Construct the sequence. */
  public A113387() {
    super(new A113381(), new Product(new A113381(), new A113381()));
  }
}
