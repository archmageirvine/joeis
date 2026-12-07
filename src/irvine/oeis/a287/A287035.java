package irvine.oeis.a287;

import irvine.oeis.a286.A286790;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287035 Column 5 of A286782.
 * @author Gregory Morse
 */
public class A287035 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287035() {
    super(6, new A286790(), (n, v) -> v.multiply(2 * n - 1));
  }
}
