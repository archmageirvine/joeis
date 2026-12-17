package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258793 a(n) = [x^n] Product_{k=1..n} 1/(x^(2*k)*(1-x^k)^2).
 * @author Gregory Morse
 */
public class A258793 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258793() {
    super(2, -2);
  }
}
