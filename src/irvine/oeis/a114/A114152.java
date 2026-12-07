package irvine.oeis.a114;

import irvine.oeis.a113.A113370;
import irvine.oeis.a113.A113394;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A114152 Triangle, read by rows, given by the product R^3*P^-1 using triangular matrices P=A113370, R=A113389.
 * @author Gregory Morse
 */
public class A114152 extends Product {

  /** Construct the sequence. */
  public A114152() {
    super(new A113394(), new Inverse(new A113370()));
  }
}
