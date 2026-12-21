package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399223 Decimal expansion of Sum_{k&gt;=1} O(2*k-2)/(2*k-1)^2, where O(k) = A350669(k)/A350670(k) is the k-th odd harmonic number (or harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A399223 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399223() {
    super(1, CR.PI.multiply(new A006752().getCR()).divide(2));
  }
}
