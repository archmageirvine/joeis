package irvine.oeis.a260;

import irvine.oeis.PalindromicWord;

/**
 * A260445 Infinite palindromic word (a(1),a(2),a(3),...) with initial word w(1) = (0,0,1) and midword sequence (a(n)); see Comments.
 * @author Gregory Morse
 */
public class A260445 extends PalindromicWord {

  /** Construct the sequence. */
  public A260445() {
    super(0, 0, 1);
  }
}
