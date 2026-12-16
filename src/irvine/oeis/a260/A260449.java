package irvine.oeis.a260;

import irvine.oeis.PalindromicWord;

/**
 * A260449 Infinite palindromic word (a(1),a(2),a(3),...) with initial word w(1) = (1,2,3) and midword sequence (a(n)); see Comments.
 * @author Gregory Morse
 */
public class A260449 extends PalindromicWord {

  /** Construct the sequence. */
  public A260449() {
    super(1, 2, 3);
  }
}
