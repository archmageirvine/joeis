package irvine.oeis.a229;

import irvine.oeis.cons.CertifiedConvergentSequence;

/**
 * A229352 Denominators of the ordinary convergents of continued fraction [2/1,3/2,4/3,5/4,...].
 * @author Gregory Morse
 */
public class A229352 extends CertifiedConvergentSequence {

  /** Construct the sequence. */
  public A229352() {
    super(1, A229350.value(false), false);
  }
}
