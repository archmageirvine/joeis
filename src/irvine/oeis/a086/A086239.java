package irvine.oeis.a086;

import irvine.math.cr.PrimeCharacterSum;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A086239 Decimal expansion of Sum_{k&gt;=2} c(k)/prime(k), where c(k) = -1 if p == 1 (mod 4) and c(k) = +1 if p == 3 (mod 4).
 * @author Gregory Morse
 */
public class A086239 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A086239() {
    super(0, PrimeCharacterSum.difference(4));
  }
}
