package irvine.oeis.a209;

import irvine.oeis.BalancedAlphabetWords;
import irvine.oeis.BalancedAlphabetWords.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A209184 Number of words, either empty or beginning with the first letter of the cyclic 5-ary alphabet, where each letter of the alphabet occurs n times and letters of neighboring word positions are equal or neighbors in the alphabet.
 * @author Gregory Morse
 */
public class A209184 extends LambdaSequence {

  /** Construct the sequence. */
  public A209184() {
    super(0, n -> BalancedAlphabetWords.count(Math.toIntExact(n), 5, Mode.CYCLE));
  }
}
