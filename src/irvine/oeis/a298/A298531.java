package irvine.oeis.a298;

import irvine.math.cr.CR;
import irvine.oeis.cons.IteratedRadicalSum;

/**
 * A298531 Decimal expansion of lim_ {n-&gt;oo} (s(0) + s(1) + ... + s(n) - (n+1)*g), where g = 2.3416277185114784317..., s(n) = (s(n - 1) + Pi)^(1/2), s(0) = Pi.
 * @author Gregory Morse
 */
public class A298531 extends IteratedRadicalSum {

  /** Construct the sequence. */
  public A298531() {
    super(1, CR.PI, CR.PI, 2);
  }
}
