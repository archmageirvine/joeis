package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298514 Decimal expansion of lim_ {n-&gt;oo} (s(0) + s(1) + ... + s(n) - (n + 1)*g), where g = (1 + sqrt (5))/2, s(n) = (s(n - 1) + 1)^(1/2), s(0) = 3.
 * @author Gregory Morse
 */
public class A298514 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298514() {
    super(1, CR.THREE, CR.ONE, 2);
  }
}
