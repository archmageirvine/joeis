package irvine.oeis.a286;

import irvine.oeis.a252.A252755;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A286550 a(n) = A252755(n) - n.
 * @author Gregory Morse
 */
public class A286550 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A286550() {
    super(0, new A252755(), (n, v) -> v.subtract(n));
  }
}
