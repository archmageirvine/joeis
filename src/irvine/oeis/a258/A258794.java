package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258794 a(n) = [x^n] Product_{k=1..n} 1/(x^(2*k)*(1-x^k)^3).
 * @author Gregory Morse
 */
public class A258794 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258794() {
    super(2, -3);
  }
}
