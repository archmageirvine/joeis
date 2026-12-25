package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145088 Row 3 of square table A145085.
 * @author Gregory Morse
 */
public class A145088 extends LambdaSequence {
  /** Construct the sequence. */
  public A145088() {
    this(new CoupledRowEgfs());
  }

  private A145088(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(true, 3, Math.toIntExact(n)));
  }
}
