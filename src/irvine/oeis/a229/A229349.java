package irvine.oeis.a229;

import irvine.oeis.cons.CertifiedConvergentSequence;

/**
 * A229349 Denominators of the ordinary convergents of continued fraction [x(1),x(2),x(3),...], where x(n) = F(n+1)/F(n), where F = A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A229349 extends CertifiedConvergentSequence {

  /** Construct the sequence. */
  public A229349() {
    super(1, A229350.value(true), false);
  }
}
