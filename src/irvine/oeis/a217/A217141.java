package irvine.oeis.a217;

import irvine.oeis.EqualTotientsSequence;

/**
 * A217141 Numbers n such that phi(n) = phi(n+12) and n is not divisible by 2.
 * @author Gregory Morse
 */
public class A217141 extends EqualTotientsSequence {

  /** Construct the sequence. */
  public A217141() {
    super(12, true);
  }
}
