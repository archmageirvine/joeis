package irvine.oeis.a217;

import irvine.oeis.EqualTotientsSequence;

/**
 * A217139 Numbers n such that phi(n) = phi(n+12), with Euler's totient function phi = A000010.
 * @author Gregory Morse
 */
public class A217139 extends EqualTotientsSequence {

  /** Construct the sequence. */
  public A217139() {
    super(12, false);
  }
}
