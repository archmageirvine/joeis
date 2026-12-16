package irvine.oeis.a260;

import irvine.oeis.PalindromicWord;

/**
 * A260446 Infinite palindromic word (a(1),a(2),a(3),...) with initial word w(1) = (0,1,0) and midword sequence (a(n)); see Comments.
 * @author Gregory Morse
 */
public class A260446 extends PalindromicWord {

  /** Construct the sequence. */
  public A260446() {
    super(0, 1, 0);
  }
}
