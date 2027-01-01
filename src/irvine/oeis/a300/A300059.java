package irvine.oeis.a300;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a279.A279767;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A300059 Numbers k such that k and k+1 are terms of A279767.
 * @author Gregory Morse
 */
public class A300059 extends IntersectionSequence {

  /** Construct the sequence. */
  public A300059() {
    super(1, new A279767(), new SimpleTransformSequence(new A279767(), n -> n.subtract(1)));
  }
}
