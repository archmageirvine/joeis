package irvine.oeis.a114;

import irvine.oeis.a113.A113378;
import irvine.oeis.a113.A113389;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A114153 Triangle, read by rows, given by the product R^-1*P^3 using triangular matrices P=A113370, R=A113389.
 * @author Gregory Morse
 */
public class A114153 extends Product {

  /** Construct the sequence. */
  public A114153() {
    super(new Inverse(new A113389()), new A113378());
  }
}
