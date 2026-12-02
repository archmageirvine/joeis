package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180782 T(n,k)=number of distinct solutions of sum{i=1..k}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180782 extends ModularProductSumSequence.Table {

  /** Construct the sequence. */
  public A180782() {
    super(1, 0);
  }
}
