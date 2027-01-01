package irvine.oeis.a161;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A161360 Decimal expansion of Product_p p#/(p#-1).
 * @author Gregory Morse
 */
public class A161360 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A161360() {
    super(1, RapidRealSum.sum(1, true, k -> CR.ONE.subtract(CR.ONE.divide(Functions.PRIMORIAL_COUNT.z(k))).log()).negate().exp());
  }
}
