package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258798 a(n) = [x^n] Product_{k=1..n} (1+x^k)^3 / x^k.
 * @author Gregory Morse
 */
public class A258798 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258798() {
    super(1, 3);
  }
}
