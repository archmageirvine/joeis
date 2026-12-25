package irvine.oeis.a293;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A293072 G.f.: Product_{m&gt;0} (1-x^m+2!*x^(2*m)).
 * @author Gregory Morse
 */
public class A293072 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A293072() {
    super(2, true);
  }
}
