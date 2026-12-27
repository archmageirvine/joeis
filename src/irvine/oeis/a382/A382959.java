package irvine.oeis.a382;

import irvine.oeis.gf.FactorialBivariateProduct;

/**
 * A382959 a(n) = (n!)^2 * [(x*y)^n] Product_{k&gt;=1} (1 + (x^k + y^k)/k!).
 * @author Gregory Morse
 */
public class A382959 extends FactorialBivariateProduct {

  /** Construct the sequence. */
  public A382959() {
    super(false);
  }
}
