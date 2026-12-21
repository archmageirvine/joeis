package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265289 Decimal expansion of Sum_{n&gt;=1} (c(2*n) - phi), where phi is the golden ratio (A001622) and c = convergents to phi.
 * @author Gregory Morse
 */
public class A265289 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265289() {
    super(0, CR.PHI, k -> 1, 1);
  }
}
