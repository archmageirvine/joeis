package irvine.oeis.a397;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397011 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(k)/k^10, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397011 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397011() {
    super(0, Zeta.zeta(11).multiply(10229).divide(2048)
      .subtract(Zeta.zeta(5).multiply(31).multiply(Zeta.zeta(6)).divide(32))
      .subtract(Zeta.zeta(4).multiply(7).multiply(Zeta.zeta(7)).divide(8))
      .subtract(Zeta.zeta(3).multiply(127).multiply(Zeta.zeta(8)).divide(128))
      .subtract(Zeta.zeta(2).multiply(Zeta.zeta(9)).divide(2)));
  }
}
