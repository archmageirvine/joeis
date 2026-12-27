package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298515 Decimal expansion of lim_ {n-&gt;oo} ((n + 1)*g - s(0) -s(1) - ... - s(n)), where g = (1 + sqrt (3))/2, s(n) = (s(n - 1) + 1/2)^(1/2), s(0) = 1.
 * @author Gregory Morse
 */
public class A298515 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298515() {
    super(0, CR.ONE, CR.HALF, 2);
  }
}
