package irvine.oeis.a260;

import irvine.oeis.PalindromicWord;

/**
 * A260450 Infinite palindromic word (a(1),a(2),a(3),...) with initial word w(1) = (1,3,2) and midword sequence (a(n)); see Comments.
 * @author Gregory Morse
 */
public class A260450 extends PalindromicWord {

  /** Construct the sequence. */
  public A260450() {
    super(1, 3, 2);
  }
}
