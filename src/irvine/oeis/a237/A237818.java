package irvine.oeis.a237;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A237818 Decimal expansion of b^b^b^..., where b equals Pi-3 (A000796).
 * @author Gregory Morse
 */
public class A237818 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A237818() {
    super(0, LambertW.principal(CR.PI.subtract(3).log().negate()).negate().exp());
  }
}
