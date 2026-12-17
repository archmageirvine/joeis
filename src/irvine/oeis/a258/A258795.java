package irvine.oeis.a258;

import irvine.oeis.gf.ShiftedPartitionProduct;

/**
 * A258795 a(n) = [x^n] Product_{k=1..n} 1/(x^(3*k)*(1-x^k)^2).
 * @author Gregory Morse
 */
public class A258795 extends ShiftedPartitionProduct {

  /** Construct the sequence. */
  public A258795() {
    super(3, -2);
  }
}
