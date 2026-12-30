package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.oeis.a341.A341908;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A402545 Decimal expansion of Sum_{k&gt;=1} H(2*k)/(2^(2*k)*k*(2*k-1)), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A402545 extends DecimalExpansionSequence {

  private static CR value() {
    final CR log = CR.THREE.divide(2).log();
    return CR.PI.square().multiply(5).divide(24).subtract(CR.LOG2.divide(2))
      .add(log.subtract(A341908.dilog(CR.TWO.divide(3))).subtract(log.multiply(CR.THREE.log())).multiply(3).divide(2));
  }

  /** Construct the sequence. */
  public A402545() {
    super(0, value());
  }
}
