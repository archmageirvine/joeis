package irvine.oeis.a247;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A247274 Decimal expansion of lambda_3, an analog of the Stolarsky-Harborth constant for the number of elements not divisible by 3 in Pascal's triangle.
 * @author Gregory Morse
 */
public class A247274 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A247274() {
    super(0, CR.THREE.divide(2).pow(CR.ONE.subtract(CR.SIX.log().divide(CR.THREE.log()))));
  }
}
