package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258789 a(n) = [x^n] Product_{k=1..n} 1/(x^(2*k)*(1-x^k)).
 * @author Gregory Morse
 */
public class A258789 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258789() {
    super(2, -1);
  }
}
