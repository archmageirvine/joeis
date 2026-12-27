package irvine.oeis.a353;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A353824 The positions of nonzero digits in the ternary expansions of n and a(n) are the same, and the k-th leftmost nonzero digit in a(n) equals modulo 3 the product of the k leftmost nonzero digits in n.
 * @author Gregory Morse
 */
public class A353824 extends LambdaSequence {

  /** Construct the sequence. */
  public A353824() {
    super(0, n -> TernaryDigitTransform.products(n, false, false, false));
  }
}
