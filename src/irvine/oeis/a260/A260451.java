package irvine.oeis.a260;

import irvine.oeis.PalindromicWord;

/**
 * A260451 Infinite palindromic word (a(1),a(2),a(3),...) with initial word w(1) = (2,3,1) and midword sequence (a(n)); see Comments.
 * @author Gregory Morse
 */
public class A260451 extends PalindromicWord {

  /** Construct the sequence. */
  public A260451() {
    super(2, 3, 1);
  }
}
