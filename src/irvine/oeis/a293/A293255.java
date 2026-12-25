package irvine.oeis.a293;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A293255 G.f.: Product_{m&gt;0} (1 - x^m + 2!*x^(2*m) - 3!*x^(3*m)).
 * @author Gregory Morse
 */
public class A293255 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A293255() {
    super(3, true);
  }
}
