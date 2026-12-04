package irvine.oeis.a356;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a355.A355944;

/**
 * A356160 Numbers k such that the smallest positive k such that n divides k*A276086(k) is equal to n, where A276086 is primorial base exp-function.
 * is primorial base exp-function.
 * @author Gregory Morse
 */
public class A356160 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A356160() {
    super(new A355944());
  }
}
