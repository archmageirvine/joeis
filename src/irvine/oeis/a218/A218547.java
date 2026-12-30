package irvine.oeis.a218;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218547 a(n) = A218617(n)+1.
 * @author Gregory Morse
 */
public class A218547 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218547() {
    super(1, new A218617(), k -> k.add(1));
  }
}
