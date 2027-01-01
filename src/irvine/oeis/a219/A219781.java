package irvine.oeis.a219;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A219781 Decimal expansion of Sum_{n = -infinity..infinity} 5^(n/2)*((1+sqrt(5))/2)^(-n^2).
 * @author Gregory Morse
 */
public class A219781 extends RapidRealSum {

  /** Construct the sequence. */
  public A219781() {
    super(1, 0, true,
      k -> k == 0 ? CR.ONE : CR.FIVE.sqrt().pow(k).add(CR.FIVE.sqrt().pow(-k)).divide(CR.PHI.pow((long) k * k)));
  }
}
