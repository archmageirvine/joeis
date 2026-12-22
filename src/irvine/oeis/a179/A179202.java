package irvine.oeis.a179;

import irvine.oeis.EqualTotientsSequence;

/**
 * A179202 Numbers n such that phi(n) = phi(n+8), with Euler's totient function phi=A000010.
 * @author Gregory Morse
 */
public class A179202 extends EqualTotientsSequence {

  /** Construct the sequence. */
  public A179202() {
    super(8, false);
  }
}
