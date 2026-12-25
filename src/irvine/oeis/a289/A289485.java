package irvine.oeis.a289;

import irvine.oeis.gf.FactorialPartitionProduct;

/**
 * A289485 G.f.: Product_{m&gt;0} (1 + x^m + 2!*x^(2*m) + 3!*x^(3*m)).
 * @author Gregory Morse
 */
public class A289485 extends FactorialPartitionProduct {

  /** Construct the sequence. */
  public A289485() {
    super(3, false);
  }
}
