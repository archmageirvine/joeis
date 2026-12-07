package irvine.oeis.a269;

import irvine.oeis.FractionalPowerAvoidingWord;

/**
 * A269517 Lexicographically least sequence of nonnegative integers that avoids a/b-powers for all a/b &gt;= 3/2.
 * @author Gregory Morse
 */
public class A269517 extends FractionalPowerAvoidingWord {

  /** Construct the sequence. */
  public A269517() {
    super(3, 2, true);
  }
}
