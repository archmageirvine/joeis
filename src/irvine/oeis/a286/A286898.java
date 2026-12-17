package irvine.oeis.a286;

import irvine.oeis.a002.A002252;

/**
 * A286898 ASCII codes of letter keys by rows on standard U.S. "QWERTY" keyboard.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A286898 extends A002252 {

  /** Construct the sequence. */
  public A286898() {
    super(KEYS.chars().toArray());
  }
}
