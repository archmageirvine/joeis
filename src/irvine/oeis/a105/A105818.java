package irvine.oeis.a105;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A105818 Continued fraction expansion of the Fibonacci nested radical (A105817).
 * @author Gregory Morse
 */
public class A105818 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A105818() {
    super(0, new A105817().getCR());
  }
}
