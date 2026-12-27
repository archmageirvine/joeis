package irvine.oeis.a341;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A341055 Inverse permutation to A341054.
 * @author Gregory Morse
 */
public class A341055 extends LambdaSequence {

  /** Construct the sequence. */
  public A341055() {
    super(0, n -> TernaryWord.prefixSum(n, true));
  }
}
