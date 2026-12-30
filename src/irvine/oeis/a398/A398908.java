package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.oeis.a341.A341908;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398908 Decimal expansion of Sum_{i,j,k&gt;=0} (-1)^(i+j+k) * i!*j!*k!/(i+j+k+2)!.
 * @author Gregory Morse
 */
public class A398908 extends DecimalExpansionSequence {

  private static CR value() {
    // Li_2(-2) = -Li_2(2/3) - log(3)^2/2.
    final CR log3 = CR.THREE.log();
    return CR.LOG2.multiply(log3).subtract(A341908.dilog(CR.TWO.divide(3))).subtract(log3.square().divide(2)).multiply(3).divide(2).add(CR.PI.square().divide(8));
  }

  /** Construct the sequence. */
  public A398908() {
    super(0, value());
  }
}
