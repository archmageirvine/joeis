package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.PalindromicWord;

/**
 * A260455
 * @author Gregory Morse
 */
public class A260455 extends PalindromicWord {

  /** Construct the sequence. */
  public A260455() {
    super(0);
  }

  @Override
  protected Z middle(final int step) {
    return (step & 1) == 0 ? null : Z.ONE;
  }
}
