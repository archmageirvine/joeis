package irvine.oeis.a287;

import irvine.oeis.a286.A286793;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287038 Column 8 of A286782.
 * @author Gregory Morse
 */
public class A287038 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287038() {
    super(9, new A286793(), (n, v) -> v.multiply(2 * n - 1));
  }
}
