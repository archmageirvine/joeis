package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298528 Decimal expansion of lim_{n-&gt;oo} ((n+1)*g - s(0) - s(1) - ... - s(n)), where g = 2.22287022972104..., s(n) = (s(n - 1) + e)^(1/2), s(0) = 1.
 * @author Gregory Morse
 */
public class A298528 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298528() {
    super(1, CR.ONE, CR.E, 2);
  }
}
