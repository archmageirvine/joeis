package irvine.oeis.a143;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A143821 Decimal expansion of the constant 1/2! + 1/5! + 1/8! + ... = 0.50835 81599 84216 ... .
 * @author Gregory Morse
 */
public class A143821 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A143821() {
    super(0, CR.THREE.sqrt().divide(2).cos()
      .subtract(CR.THREE.divide(2).exp())
      .add(CR.THREE.sqrt().multiply(CR.THREE.sqrt().divide(2).sin())).divide(CR.HALF.exp().multiply(3)).negate());
  }
}
