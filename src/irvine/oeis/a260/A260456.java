package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.PalindromicWord;

/**
 * A260456 Infinite palindromic word (a(1),a(2),a(3),...) with initial word w(1) = 1 and midword sequence (0,null,0,null,0,null,...); see Comments.
 * @author Gregory Morse
 */
public class A260456 extends PalindromicWord {

  /** Construct the sequence. */
  public A260456() {
    super(1);
  }

  @Override
  protected Z middle(final int step) {
    return (step & 1) == 0 ? null : Z.ZERO;
  }
}
