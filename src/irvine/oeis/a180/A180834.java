package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180834 T(n,k)=number of distinct solutions of sum{i=1..k}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180834 extends ModularProductSumSequence.Table {

  /** Construct the sequence. */
  public A180834() {
    super(2, 1);
  }
}
