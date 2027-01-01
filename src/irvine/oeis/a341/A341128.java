package irvine.oeis.a341;

import irvine.oeis.FilterPositionSequence;

/**
 * A341128 Numbers k such that A341117(k) is prime.
 * @author Gregory Morse
 */
public class A341128 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A341128() {
    super(1, 1, new A341117(), v -> v.isProbablePrime());
  }
}
