package irvine.oeis.a277;

import irvine.oeis.FractionalPowerAvoidingWord;

/**
 * A277141 Lexicographically least sequence of nonnegative integers that avoids a/b-powers for all a/b &gt;= 4/3.
 * @author Gregory Morse
 */
public class A277141 extends FractionalPowerAvoidingWord {

  /** Construct the sequence. */
  public A277141() {
    super(4, 3, true);
  }
}
