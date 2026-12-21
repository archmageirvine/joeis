package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397550 Decimal expansion of Integral_{0..1} Li_4(x)^2 dx, where Li_4 is the polylogarithm function.
 * @author Gregory Morse
 */
public class A397550 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397550() {
    super(0, CR.valueOf(70)
      .subtract(Zeta.zeta(2).multiply(30))
      .subtract(Zeta.zeta(3).multiply(30))
      .add(Zeta.zeta(4).multiply(23))
      .subtract(Zeta.zeta(5).multiply(6))
      .subtract(Zeta.zeta(2).multiply(4).multiply(Zeta.zeta(3)))
      .add(Zeta.zeta(6).multiply(7).divide(2))
      .add(Zeta.zeta(3).square().multiply(2))
      .subtract(Zeta.zeta(3).multiply(2).multiply(Zeta.zeta(4)))
      .add(Zeta.zeta(8).multiply(7).divide(6)));
  }
}
