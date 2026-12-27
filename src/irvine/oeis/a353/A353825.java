package irvine.oeis.a353;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A353825 Inverse permutation to A353824.
 * @author Gregory Morse
 */
public class A353825 extends LambdaSequence {

  /** Construct the sequence. */
  public A353825() {
    super(0, n -> TernaryDigitTransform.products(n, false, false, true));
  }
}
