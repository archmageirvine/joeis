package irvine.oeis.a114;

import irvine.oeis.a113.A113381;
import irvine.oeis.a113.A113392;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A114150 Triangle, read by rows, given by the product R^2*Q^-1 = Q^3*P^-2 using triangular matrices P=A113370, Q=A113381, R=A113389.
 * @author Gregory Morse
 */
public class A114150 extends Product {

  /** Construct the sequence. */
  public A114150() {
    super(new A113392(), new Inverse(new A113381()));
  }
}
