package irvine.oeis.a287;

import irvine.oeis.a286.A286791;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287036 Column 6 of A286782.
 * @author Gregory Morse
 */
public class A287036 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287036() {
    super(7, new A286791(), (n, v) -> v.multiply(2 * n - 1));
  }
}
