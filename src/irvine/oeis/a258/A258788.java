package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258788 a(n) = [x^n] Product_{k=1..n} 1/(x^k*(1-x^k)).
 * @author Gregory Morse
 */
public class A258788 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258788() {
    super(1, -1);
  }
}
