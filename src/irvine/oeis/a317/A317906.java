package irvine.oeis.a317;

import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.KhinchinPowerMean;

/**
 * A317906 Expansion of Khinchin's constant in base 2 (or, binary expansion of Khinchin's constant).
 * @author Gregory Morse
 */
public class A317906 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A317906() {
    super(1, KhinchinPowerMean.geometricMean(), 2);
  }
}
