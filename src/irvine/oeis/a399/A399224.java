package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399224 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * O(k,2)/k, where O(k,2) = A120268(k)/A128492(k) is the k-th odd harmonic number (or harmonic number of the second kind) of order 2.
 * @author Gregory Morse
 */
public class A399224 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399224() {
    super(0, Zeta.zeta(3).multiply(7).divide(4).subtract(CR.PI.multiply(new A006752().getCR()).divide(2)));
  }
}
