package irvine.oeis.a383;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidRealSum;

/**
 * A383903 Decimal expansion of Meissel Prime theta function at x = 2 : Sum_{p prime} 1/exp(2*p).
 * @author Gregory Morse
 */
public class A383903 extends RapidRealSum {

  /** Construct the sequence. */
  public A383903() {
    super(0, 1, true,
      k -> CR.valueOf(Functions.PRIME.z(k)).multiply(-2).exp());
  }
}
