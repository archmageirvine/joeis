package irvine.oeis.a255;

import irvine.oeis.a111.A111293;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A255196 The continued fraction expansion of Pi! (A111293).
 * @author Gregory Morse
 */
public class A255196 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A255196() {
    super(0, new A111293().getCR());
  }
}
