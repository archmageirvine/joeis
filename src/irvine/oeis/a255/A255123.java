package irvine.oeis.a255;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A255123 a(n) = A255056(n) - A255053(n).
 * @author Gregory Morse
 */
public class A255123 extends PairTransformSequence {

  /** Construct the sequence. */
  public A255123() {
    super(0, new A255053(), new A255056(), (n, u, v) -> v.subtract(u));
  }
}
