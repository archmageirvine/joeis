package irvine.oeis.a099;

import irvine.oeis.a070.A070769;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A099803 Continued fraction for Soldner's constant.
 * @author Gregory Morse
 */
public class A099803 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A099803() {
    super(0, new A070769().getCR());
  }
}
