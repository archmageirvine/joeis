package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A128173 Numbers in ternary reflected Gray code order.
 * @author Gregory Morse
 */
public class A128173 extends LambdaSequence {

  /** Construct the sequence. */
  public A128173() {
    super(0, n -> TernaryWord.gray(n, false));
  }
}
