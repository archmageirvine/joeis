package irvine.oeis.a397;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397008 Decimal expansion of Sum_{k&gt;=1} H(k)/k^10, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397008 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397008() {
    super(1, Zeta.zeta(11).multiply(6)
      .subtract(Zeta.zeta(2).multiply(Zeta.zeta(9)))
      .subtract(Zeta.zeta(3).multiply(Zeta.zeta(8)))
      .subtract(Zeta.zeta(4).multiply(Zeta.zeta(7)))
      .subtract(Zeta.zeta(5).multiply(Zeta.zeta(6))));
  }
}
