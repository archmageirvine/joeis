package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113374 Triangle, read by rows, equal to the matrix square of A113370. Also given by the product: P^2 = Q*(R^-2)*Q^3, using triangular matrices P=A113370, Q=A113381 and R=A113389.
 * @author Gregory Morse
 */
public class A113374 extends Product {

  /** Construct the sequence. */
  public A113374() {
    super(new A113370(), new A113370());
  }
}
