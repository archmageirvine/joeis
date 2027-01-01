package irvine.oeis.a323;

import irvine.oeis.ComplementSequence;

/**
 * A323049 Numbers that are neither 5-smooth nor a sum of two 5-smooth numbers.
 * @author Gregory Morse
 */
public class A323049 extends ComplementSequence {

  /** Construct the sequence. */
  public A323049() {
    super(1, new A323048());
  }
}
