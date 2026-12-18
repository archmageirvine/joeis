package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A401789.3 - 15499 / (600 Pi^2) + 35 zeta(3) / (16 Pi^2).
 * @author Sean A. Irvine
 */
public class A403793 extends DecimalExpansionSequence {

  private static final CR PI2 = CR.PI.square();

  /** Construct the sequence. */
  public A403793() {
    super(0, CR.THREE.subtract(CR.valueOf(15499).divide(PI2.multiply(600))).add(Zeta.zeta(3).multiply(35).divide(PI2.multiply(16))));
  }
}
