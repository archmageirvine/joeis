package irvine.oeis.a138;

import irvine.oeis.FilterPositionSequence;

/**
 * A138790 Numbers k such that A138793(k) is prime.
 * @author Georg Fischer
 */
public class A138790 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A138790() {
    super(1, 1, new A138793(), n -> n.bigIntegerValue().isProbablePrime(40) && n.isProbablePrime());
  }
}
