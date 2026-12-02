package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180803 T(n,k)=number of distinct solutions to sum{i=1..k}(x(2i-1)*x(2i)) == 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180803 extends ModularProductSumSequence.Table {

  /** Construct the sequence. */
  public A180803() {
    super(0, 0);
  }
}
