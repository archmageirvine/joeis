package irvine.oeis.a383;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A383901 Decimal expansion of Meissel Prime theta function at 1 : Sum_{p prime} 1/exp(p).
 * @author Gregory Morse
 */
public class A383901 extends RapidRealSum {

  /** Construct the sequence. */
  public A383901() {
    super(0, 1, true,
      k -> CR.valueOf(Functions.PRIME.z(k)).multiply(-1).exp());
  }
}
