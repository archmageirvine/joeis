package irvine.oeis.a353;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A353829 Inverse permutation to A353828.
 * @author Gregory Morse
 */
public class A353829 extends LambdaSequence {

  /** Construct the sequence. */
  public A353829() {
    super(0, n -> TernaryDigitTransform.products(n, true, false, true));
  }
}
