package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258797 a(n) = [x^n] Product_{k=1..n} (1+x^k)^2 / x^k.
 * @author Gregory Morse
 */
public class A258797 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258797() {
    super(1, 2);
  }
}
