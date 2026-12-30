package irvine.oeis.a122;

import irvine.oeis.FilterPositionSequence;

/**
 * A122151 Indices n such that A122150[n] is a prime.
 * @author Gregory Morse
 */
public class A122151 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A122151() {
    super(1, 1, new A122150(), k -> k.isProbablePrime());
  }
}
