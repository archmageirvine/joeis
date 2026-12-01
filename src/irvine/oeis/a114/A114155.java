package irvine.oeis.a114;

import irvine.oeis.a113.A113378;
import irvine.oeis.a113.A113384;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A114155 Triangle, read by rows, given by the product Q^-2*P^3 using triangular matrices P=A113370, Q=A113381.
 * @author Gregory Morse
 */
public class A114155 extends Product {

  /** Construct the sequence. */
  public A114155() {
    super(new Inverse(new A113384()), new A113378());
  }
}
