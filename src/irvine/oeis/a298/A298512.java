package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298512 Decimal expansion of lim_{n-&gt;oo} ((n + 1)*phi - s(0) - s(1) - ... - s(n)), where phi = (1+sqrt(5))/2, s(n) = (s(n - 1) + 1)^(1/2), s(0) = 1.
 * @author Gregory Morse
 */
public class A298512 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298512() {
    super(0, CR.ONE, CR.ONE, 2);
  }
}
