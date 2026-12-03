package irvine.oeis.a287;

import irvine.oeis.a286.A286789;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A287034 Column 4 of A286782.
 * @author Gregory Morse
 */
public class A287034 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A287034() {
    super(5, new A286789(), (n, v) -> v.multiply(2 * n - 1));
  }
}
