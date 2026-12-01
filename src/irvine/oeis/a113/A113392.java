package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113392 Triangle, read by rows, equal to the matrix square of triangle A113389. Also given by the matrix product: R^2 = Q^3*(P^-2)*Q, using triangular matrices P=A113370, Q=A113381 and R=A113389.
 * @author Gregory Morse
 */
public class A113392 extends Product {

  /** Construct the sequence. */
  public A113392() {
    super(new A113389(), new A113389());
  }
}
