package irvine.oeis.a289;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A289486 G.f.: Product_{m&gt;0} (1 + x^m + 2!*x^(2*m) + 3!*x^(3*m) + 4!*x^(4*m)).
 * @author Gregory Morse
 */
public class A289486 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A289486() {
    super(4, false);
  }
}
