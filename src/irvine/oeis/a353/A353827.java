package irvine.oeis.a353;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A353827 Inverse permutation to A353826.
 * @author Gregory Morse
 */
public class A353827 extends LambdaSequence {

  /** Construct the sequence. */
  public A353827() {
    super(0, n -> TernaryDigitTransform.products(n, false, true, true));
  }
}
