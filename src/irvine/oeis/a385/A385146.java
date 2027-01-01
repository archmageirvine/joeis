package irvine.oeis.a385;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A385146 Pentagonal numbers that are five times another pentagonal number.
 * @author Gregory Morse
 */
public class A385146 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A385146() {
    super(1, new A385152(), n -> n.multiply(5));
  }
}
