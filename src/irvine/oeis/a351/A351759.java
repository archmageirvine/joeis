package irvine.oeis.a351;

import irvine.oeis.BalancedAlphabetWords;
import irvine.oeis.BalancedAlphabetWords.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A351759 Number of words either empty or beginning with the first letter of the n-ary alphabet, where each letter of the alphabet occurs n times and letters of neighboring word positions are equal or neighbors in the alphabet.
 * @author Gregory Morse
 */
public class A351759 extends LambdaSequence {

  /** Construct the sequence. */
  public A351759() {
    super(0, n -> BalancedAlphabetWords.count(Math.toIntExact(n), Math.toIntExact(n), Mode.PATH));
  }
}
