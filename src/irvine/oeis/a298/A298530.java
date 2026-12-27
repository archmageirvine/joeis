package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298530 Decimal expansion of lim_ {n-&gt;oo} ((n+1)*g - s(0) - s(1) - ... - s(n)), where g = 2.3416277185114784317..., s(n) = (s(n - 1) + Pi)^(1/2), s(0) = 1.
 * @author Gregory Morse
 */
public class A298530 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298530() {
    super(1, CR.ONE, CR.PI, 2);
  }
}
