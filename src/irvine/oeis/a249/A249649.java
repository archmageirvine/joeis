package irvine.oeis.a249;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A249649 Decimal expansion of Integral_{x = 0..1} Li_3(x) dx, where Li_3 is the trilogarithm function.
 * @author Gregory Morse
 */
public class A249649 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A249649() {
    super(0, CR.ONE.subtract(Zeta.zeta(2)).add(Zeta.zeta(3)));
  }
}
