package irvine.oeis.a114;

import irvine.oeis.a113.A113387;
import irvine.oeis.a113.A113392;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A114151 Triangle, read by rows, given by the product R^-2*Q^3 = Q^-1*P^2 using triangular matrices P=A113370, Q=A113381, R=A113389.
 * @author Gregory Morse
 */
public class A114151 extends Product {

  /** Construct the sequence. */
  public A114151() {
    super(new Inverse(new A113392()), new A113387());
  }
}
