package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265290 Decimal expansion of Sum_{n&gt;=1} |phi - c(n)|, where phi is the golden ratio (A001622) and c(n) are the convergents to phi.
 * @author Gregory Morse
 */
public class A265290 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265290() {
    super(1, CR.PHI, k -> 1, 0);
  }
}
