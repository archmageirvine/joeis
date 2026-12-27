package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298524 Decimal expansion of lim_ {n-&gt;oo} ((n+1)*g - s(0) - s(1) - ... - s(n)), where g = 1.790044015672757..., s(n) = (s(n - 1) + sqrt(2))^(1/2), s(0) = 1.
 * @author Gregory Morse
 */
public class A298524 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298524() {
    super(1, CR.ONE, CR.SQRT2, 2);
  }
}
