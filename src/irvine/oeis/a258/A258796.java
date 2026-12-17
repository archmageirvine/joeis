package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258796 a(n) = [x^n] Product_{k=1..n} 1/(x^(3*k)*(1-x^k)^3).
 * @author Gregory Morse
 */
public class A258796 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258796() {
    super(3, -3);
  }
}
