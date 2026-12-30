package irvine.oeis.a218;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218605 a(n) = A218607(n-1) + 1.
 * @author Gregory Morse
 */
public class A218605 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218605() {
    super(1, new A218607(), k -> k.add(1));
  }
}
