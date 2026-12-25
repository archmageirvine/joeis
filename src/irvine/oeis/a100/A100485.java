package irvine.oeis.a100;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.KhinchinPowerMean;

/**
 * A100485 Decimal expansion of: (1) a simple-continued-fraction-like nesting in which all "partial quotients" are Khinchin's constant (A002210), or, equivalently, (2) the positive solution p of the polynomial p^2 - Khinchin*p - 1 = 0.
 * @author Gregory Morse
 */
public class A100485 extends DecimalExpansionSequence {

  private static CR root() {
    final CR k = KhinchinPowerMean.geometricMean();
    return k.add(k.multiply(k).add(CR.FOUR).sqrt()).divide(CR.TWO);
  }

  /** Construct the sequence. */
  public A100485() {
    super(1, root());
  }
}
