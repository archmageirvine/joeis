package irvine.oeis.a259;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A259173 Decimal expansion of the positive solution x to Sum_{k&gt;=1} 1/(k^2 + x) = 1.
 * @author Gregory Morse
 */
public class A259173 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A259173() {
    super(1, CR.ONE, CR.TWO,
      x -> CR.PI.multiply(x.sqrt()).divide(CR.PI.multiply(x.sqrt()).tanh()).subtract(x.multiply(2)).subtract(1));
  }
}
