package irvine.oeis.a388;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A388016 Odd squares k, multiples of 3 and non-multiples of 5, such that sigma(k)/k &gt;= 5/3.
 * @author Gregory Morse
 */
public class A388016 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A388016() {
    super(1, new A388015(), v -> v.square());
  }
}
