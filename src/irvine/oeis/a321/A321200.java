package irvine.oeis.a321;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A321200 Alternating row sums of Riordan triangle A321198.
 * @author Gregory Morse
 */
public class A321200 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A321200() {
    super(0, new A321198(), n -> n + 1);
  }
}
