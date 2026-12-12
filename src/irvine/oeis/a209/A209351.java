package irvine.oeis.a209;

import irvine.oeis.BalancedAlphabetWords;
import irvine.oeis.BalancedAlphabetWords.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A209351 Number of initially rising meander words, where each letter of the cyclic 5-ary alphabet occurs n times.
 * @author Gregory Morse
 */
public class A209351 extends LambdaSequence {

  /** Construct the sequence. */
  public A209351() {
    super(0, n -> BalancedAlphabetWords.count(Math.toIntExact(n), 5, Mode.RISING));
  }
}
