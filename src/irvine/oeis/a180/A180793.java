package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180793 T(n,k) = number of distinct solutions of Sum_{i=1..k} (x(2i-1)*x(2i)) == 1 (mod n), with x() only in {1..n-1}.
 * @author Gregory Morse
 */
public class A180793 extends ModularProductSumSequence.Table {

  /** Construct the sequence. */
  public A180793() {
    super(1, 1);
  }
}
