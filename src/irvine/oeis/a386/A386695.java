package irvine.oeis.a386;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A386695 Decimal expansion of the volume of a snub disphenoid with unit edges.
 * @author Gregory Morse
 */
public class A386695 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A386695() {
    super(0, Polynomial.create(-4, 0, -2160, 0, -1377, 0, 5832), CR.valueOf(0.75), CR.valueOf(0.875));
  }
}
