package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298516 Decimal expansion of lim_ {n-&gt;oo} (2n+2 - s(0) - s(1) - ... - s(n)), where s(n) = (s(n - 1) + 2)^(1/2), s(0) = 1.
 * @author Gregory Morse
 */
public class A298516 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298516() {
    super(1, CR.ONE, CR.TWO, 2);
  }
}
