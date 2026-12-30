package irvine.oeis.a221;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A221566 Decimal expansion of b^b^b^..., where b equals e-2 (A001113).
 * @author Gregory Morse
 */
public class A221566 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A221566() {
    super(0, LambertW.principal(CR.E.subtract(2).log().negate()).negate().exp());
  }
}
