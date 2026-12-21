package irvine.oeis.a386;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A386564 Decimal expansion of Integral_{x=0..1} Integral_{y=0..1} Integral_{z=0..1} ({x/y}*{y/z}*{z/x})^3 dx dy dz, where {w} is the fractional part of w.
 * @author Gregory Morse
 */
public class A386564 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A386564() {
    super(0, CR.ONE
      .subtract(Zeta.zeta(2)
        .add(Zeta.zeta(3))
        .add(Zeta.zeta(4)).multiply(3).divide(8))
      .add(Zeta.zeta(6).multiply(21).divide(320))
      .add(Zeta.zeta(8).multiply(7).divide(160))
      .add(Zeta.zeta(3).square().divide(40))
      .add(Zeta.zeta(2).multiply(Zeta.zeta(3)).divide(40))
      .add(Zeta.zeta(2).multiply(Zeta.zeta(5)).divide(20))
      .add(Zeta.zeta(3).multiply(Zeta.zeta(4)).divide(16))
      .add(Zeta.zeta(3).multiply(Zeta.zeta(5)).divide(20))
      .add(Zeta.zeta(4).multiply(Zeta.zeta(5)).divide(20)));
  }
}
