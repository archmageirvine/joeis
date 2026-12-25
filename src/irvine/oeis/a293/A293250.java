package irvine.oeis.a293;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A293250 G.f.: Product_{m&gt;0} (1 + x^m + 2!*x^(2*m) + 3!*x^(3*m) + 4!*x^(4*m) + 5!*x^(5*m)).
 * @author Gregory Morse
 */
public class A293250 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A293250() {
    super(5, false);
  }
}
