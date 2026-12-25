package irvine.oeis.a127;

import irvine.oeis.cons.CertifiedConvergentSequence;
import irvine.oeis.cons.KhinchinPowerMean;

/**
 * A127006 Denominators of convergents to Khinchin's constant.
 * @author Gregory Morse
 */
public class A127006 extends CertifiedConvergentSequence {

  /** Construct the sequence. */
  public A127006() {
    super(1, KhinchinPowerMean.geometricMean(), false);
  }
}
