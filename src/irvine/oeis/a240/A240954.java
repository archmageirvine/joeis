package irvine.oeis.a240;

import irvine.oeis.BalancedAlphabetWords;
import irvine.oeis.BalancedAlphabetWords.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A240954 Number of initially rising meander words, where each letter of the cyclic n-ary alphabet occurs three times.
 * @author Gregory Morse
 */
public class A240954 extends LambdaSequence {

  /** Construct the sequence. */
  public A240954() {
    super(0, n -> BalancedAlphabetWords.count(3, Math.toIntExact(n), Mode.RISING));
  }
}
