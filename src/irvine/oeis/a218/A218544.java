package irvine.oeis.a218;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218544 a(n) = A218784(n)+1.
 * @author Gregory Morse
 */
public class A218544 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218544() {
    super(0, new A218784(), k -> k.add(1));
  }
}
