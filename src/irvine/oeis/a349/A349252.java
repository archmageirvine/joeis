package irvine.oeis.a349;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A349252 Decimal expansion of Sum_{k&gt;=1} (-1)^k * log(k) / k^4.
 * @author Gregory Morse
 */
public class A349252 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A349252() {
    super(0, CR.LOG2.subtract(new PrimeLogSum(4, false).multiply(7)).multiply(Zeta.zeta(4)).divide(8));
  }
}
