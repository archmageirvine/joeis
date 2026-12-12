package irvine.oeis.a209;

import irvine.oeis.BalancedAlphabetWords;
import irvine.oeis.BalancedAlphabetWords.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A209183 Number of words, either empty or beginning with the first letter of the cyclic 4-ary alphabet, where each letter of the alphabet occurs n times and letters of neighboring word positions are equal or neighbors in the alphabet.
 * @author Gregory Morse
 */
public class A209183 extends LambdaSequence {

  /** Construct the sequence. */
  public A209183() {
    super(0, n -> BalancedAlphabetWords.count(Math.toIntExact(n), 4, Mode.CYCLE));
  }
}
