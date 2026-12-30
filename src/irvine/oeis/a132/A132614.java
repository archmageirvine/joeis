package irvine.oeis.a132;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132614 Column 1 of triangle A132610 divided by row index less one.
 * @author Gregory Morse
 */
public class A132614 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132614() {
    super(1, new A132612().skip(1), (n, t) -> t.divide(n));
  }
}
