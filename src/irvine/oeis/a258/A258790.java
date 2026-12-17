package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258790 a(n) = [x^n] Product_{k=1..n} 1/(x^(3*k)*(1-x^k)).
 * @author Gregory Morse
 */
public class A258790 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258790() {
    super(3, -1);
  }
}
