package irvine.oeis.a114;

import irvine.oeis.a113.A113384;
import irvine.oeis.a113.A113394;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A114154 Triangle, read by rows, given by the product R^3*Q^-2 using triangular matrices Q=A113381, R=A113389.
 * @author Gregory Morse
 */
public class A114154 extends Product {

  /** Construct the sequence. */
  public A114154() {
    super(new A113394(), new Inverse(new A113384()));
  }
}
