package irvine.oeis.a147;

import irvine.math.cr.CR;
import irvine.oeis.InverseSequence;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A147584 First appearance of n in continued fraction for sqrt(2)+sqrt(3).
 * @author Gregory Morse
 */
public class A147584 extends InverseSequence {

  /** Construct the sequence. */
  public A147584() {
    super(1, 1, new CertifiedContinuedFractionSequence(1, CR.SQRT2.add(CR.THREE.sqrt())), 1);
  }
}
