package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298519 Decimal expansion of lim_ {n-&gt;oo} (s(0) + s(1) + ... + s(n) - (n+1)*g), where g = 1.324717957..., s(n) = (s(n - 1) + 1)^(1/3), s(0) = 2.
 * @author Gregory Morse
 */
public class A298519 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298519() {
    super(0, CR.TWO, CR.ONE, 3);
  }
}
