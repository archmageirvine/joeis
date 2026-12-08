package irvine.oeis.a182;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A182634 Toothpick sequence on hexagonal net starting at the vertex of an infinite 120-degree wedge.
 * @author Gregory Morse
 */
public class A182634 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A182634() {
    super(0, new A182632(), v -> v.divide(3));
  }
}
