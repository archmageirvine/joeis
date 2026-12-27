package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298532 Decimal expansion of lim_{n-&gt;oo} ((n+1)*g - s(0) - s(1) - ... - s(n)), where g = 1.866760399173862092990..., s(n) = (s(n - 1) + phi)^(1/2), s(0) = phi = (1+sqrt(5))/2 (golden ratio).
 * @author Gregory Morse
 */
public class A298532 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298532() {
    super(0, CR.PHI, CR.PHI, 2);
  }
}
