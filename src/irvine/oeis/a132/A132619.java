package irvine.oeis.a132;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132619 Column 1 of triangle A132615 divided by twice the row index less 1.
 * @author Gregory Morse
 */
public class A132619 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132619() {
    super(0, new A132617().skip(1), (n, t) -> t.divide(2L * n + 1));
  }
}
