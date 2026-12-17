package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258792 a(n) = [x^n] Product_{k=1..n} 1/(x^k*(1-x^k)^3).
 * @author Gregory Morse
 */
public class A258792 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258792() {
    super(1, -3);
  }
}
