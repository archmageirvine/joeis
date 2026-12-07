package irvine.oeis.a277;

import irvine.oeis.FractionalPowerAvoidingWord;

/**
 * A277162 Lexicographically least sequence of nonnegative integers that avoids 10/9-powers.
 * @author Gregory Morse
 */
public class A277162 extends FractionalPowerAvoidingWord {

  /** Construct the sequence. */
  public A277162() {
    super(10, 9, false);
  }
}
