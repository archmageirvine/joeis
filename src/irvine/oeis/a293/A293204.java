package irvine.oeis.a293;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A293204 G.f.: Product_{m&gt;0} (1+x^m+2!*x^(2*m)).
 * @author Gregory Morse
 */
public class A293204 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A293204() {
    super(2, false);
  }
}
