package irvine.oeis.a393;

import irvine.math.cr.CR;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393117 Decimal expansion of Sum_{k&gt;=1} (AO(k-1)/k)^2, where AO(k) = A007509(k)/A352395(k) is the k-th alternating odd harmonic number (or skew-harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A393117 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393117() {
    super(1, CR.PI.pow(4).divide(32).subtract(new A006752().getCR().square().multiply(2)));
  }
}
