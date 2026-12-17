package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258791 a(n) = [x^n] Product_{k=1..n} 1/(x^k*(1-x^k)^2).
 * @author Gregory Morse
 */
public class A258791 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258791() {
    super(1, -2);
  }
}
