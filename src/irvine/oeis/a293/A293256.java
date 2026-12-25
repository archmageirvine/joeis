package irvine.oeis.a293;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A293256 G.f.: Product_{m&gt;0} (1 - x^m + 2!*x^(2*m) - 3!*x^(3*m) + 4!*x^(4*m)).
 * @author Gregory Morse
 */
public class A293256 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A293256() {
    super(4, true);
  }
}
