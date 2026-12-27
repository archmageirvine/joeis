package irvine.oeis.a353;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A353826 The positions of nonzero digits in the ternary expansions of n and a(n) are the same, and the k-th rightmost nonzero digit in a(n) equals modulo 3 the product of the k rightmost nonzero digits in n.
 * @author Gregory Morse
 */
public class A353826 extends LambdaSequence {

  /** Construct the sequence. */
  public A353826() {
    super(0, n -> TernaryDigitTransform.products(n, false, true, false));
  }
}
