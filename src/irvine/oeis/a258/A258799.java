package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258799 a(n) = [x^n] Product_{k=1..n} (1+x^k)^3 / x^(2*k).
 * @author Gregory Morse
 */
public class A258799 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258799() {
    super(2, 3);
  }
}
