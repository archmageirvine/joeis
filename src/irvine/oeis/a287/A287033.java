package irvine.oeis.a287;

import irvine.oeis.a286.A286788;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287033 Column 3 of A286782.
 * @author Gregory Morse
 */
public class A287033 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287033() {
    super(4, new A286788(), (n, v) -> v.multiply(2 * n - 1));
  }
}
