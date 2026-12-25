package irvine.oeis.a293;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A293257 G.f.: Product_{m&gt;0} (1 - x^m + 2!*x^(2*m) - 3!*x^(3*m) + 4!*x^(4*m) - 5!*x^(5*m)).
 * @author Gregory Morse
 */
public class A293257 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A293257() {
    super(5, true);
  }
}
