package irvine.oeis.a293;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRealSum;

/**
 * A293381 Decimal expansion of Sum_{n&gt;=1} (3^n - 2)^n / (n * 2^n * 3^(n^2)).
 * @author Gregory Morse
 */
public class A293381 extends RapidRealSum {

  /** Construct the sequence. */
  public A293381() {
    super(0, 1, false,
      k -> CR.ONE.subtract(CR.TWO.divide(Z.THREE.pow(k))).divide(2).pow(k).divide(k));
  }
}
