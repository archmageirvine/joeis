package irvine.oeis.a218;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218606 a(n) = A218608(n-1) + 1.
 * @author Gregory Morse
 */
public class A218606 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218606() {
    super(1, new A218608(), k -> k.add(1));
  }
}
