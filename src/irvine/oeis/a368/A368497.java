package irvine.oeis.a368;

import irvine.math.cr.CR;
import irvine.oeis.a249.A249270;
import irvine.oeis.a340.A340469;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;

/**
 * A368497 Decimal expansion of the fixed point c = S(c) of S(x) = Sum_{k&gt;=1} (prime(k) - x) / Product_{i=1..k-1} prime(i).
 * @author Gregory Morse
 */
public class A368497 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A368497() {
    super(fixedPoint());
  }

  private static CR fixedPoint() {
    final CR mean = new A249270().getCR();
    final CR reciprocalSum = mean.subtract(new A340469().getCR());
    return mean.add(reciprocalSum).divide(reciprocalSum.add(CR.ONE));
  }
}
