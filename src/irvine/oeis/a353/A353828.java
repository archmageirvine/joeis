package irvine.oeis.a353;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A353828 The positions of nonzero digits in the balanced ternary expansions of n and a(n) are the same, and the k-th leftmost nonzero digit in a(n) equals the product of the k leftmost nonzero digits in n.
 * @author Gregory Morse
 */
public class A353828 extends LambdaSequence {

  /** Construct the sequence. */
  public A353828() {
    super(0, n -> TernaryDigitTransform.products(n, true, false, false));
  }
}
