package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298518 Decimal expansion of lim_ {n-&gt;oo} ((n + 1)*g - s(0) - s(1) - ... - s(n)), where g = 1.324717957..., s(n) = (s(n - 1) + 1)^(1/3), s(0) = 1.
 * @author Gregory Morse
 */
public class A298518 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298518() {
    super(0, CR.ONE, CR.ONE, 3);
  }
}
