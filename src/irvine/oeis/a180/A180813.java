package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180813 T(n,k)=number of distinct solutions of sum{i=1..k}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180813 extends ModularProductSumSequence.Table {

  /** Construct the sequence. */
  public A180813() {
    super(0, 1);
  }
}
