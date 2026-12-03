package irvine.oeis.a287;

import irvine.oeis.a286.A286786;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287031 Column 1 of A286782.
 * @author Gregory Morse
 */
public class A287031 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287031() {
    super(2, new A286786(), (n, v) -> v.multiply(2 * n - 1));
  }
}
