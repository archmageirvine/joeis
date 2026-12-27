package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298525 Decimal expansion of lim_ {n-&gt;oo} (s(0) + s(1) + ... + s(n) - (n+1)*g), where g = 1.790044015672757..., s(n) = (s(n - 1) + sqrt(2))^(1/2), s(0) = 2.
 * @author Gregory Morse
 */
public class A298525 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298525() {
    super(0, CR.TWO, CR.SQRT2, 2);
  }
}
