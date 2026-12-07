package irvine.oeis.a287;

import irvine.oeis.a286.A286792;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287037 Column 7 of A286782.
 * @author Gregory Morse
 */
public class A287037 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287037() {
    super(8, new A286792(), (n, v) -> v.multiply(2 * n - 1));
  }
}
