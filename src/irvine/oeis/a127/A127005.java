package irvine.oeis.a127;

import irvine.oeis.cons.CertifiedConvergentSequence;
import irvine.oeis.cons.KhinchinPowerMean;

/**
 * A127005 Numerators of convergents to Khinchin's constant.
 * @author Gregory Morse
 */
public class A127005 extends CertifiedConvergentSequence {

  /** Construct the sequence. */
  public A127005() {
    super(1, KhinchinPowerMean.geometricMean(), true);
  }
}
