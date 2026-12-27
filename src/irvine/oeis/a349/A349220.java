package irvine.oeis.a349;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A349220 Decimal expansion of Sum_{k&gt;=1} (-1)^k * log(k) / k^3.
 * @author Gregory Morse
 */
public class A349220 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A349220() {
    super(0, CR.LOG2.subtract(new PrimeLogSum(3, false).multiply(3)).multiply(Zeta.zeta(3)).divide(4));
  }
}
