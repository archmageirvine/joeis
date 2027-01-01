package irvine.oeis.a361;

import irvine.oeis.FilterPositionSequence;

/**
 * A361969 Numbers k with a single solution x to the equation uphi(x) = k, where uphi is the unitary totient function (A047994).
 * @author Gregory Morse
 */
public class A361969 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361969() {
    super(1, 1, new A361967(), 1L);
  }
}
