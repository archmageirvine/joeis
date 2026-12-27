package irvine.oeis.a378;

import irvine.oeis.DifferenceSequence;

/**
 * A378725 a(n) = A378724(n+1) - A378724(n).
 * @author Gregory Morse
 */
public class A378725 extends DifferenceSequence {

  /** Construct the sequence. */
  public A378725() {
    super(1, new A378724());
  }
}
