package irvine.oeis.a161;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SplitAeratedProductSequence;

/**
 * A161993 A006005 (shifted) convolved with all of its regularly "aerated" variants.
 * @author Gregory Morse
 */
public class A161993 extends SplitAeratedProductSequence {
  /** Construct the sequence. */
  public A161993() {
    super(new PrependSequence(0, new A000040().skip(1), 1), 24);
  }
}
