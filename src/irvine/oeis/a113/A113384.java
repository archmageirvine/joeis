package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113384 Triangle, read by rows, equal to the matrix square of A113381. Also given by: Q^2 = R*P = R*Q*(R^-2)*Q*R = P*Q*(P^-2)*Q*P, using triangular matrices P=A113370, Q=A113381 and R=A113389.
 * @author Gregory Morse
 */
public class A113384 extends Product {

  /** Construct the sequence. */
  public A113384() {
    super(new A113381(), new A113381());
  }
}
