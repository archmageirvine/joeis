package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145083 Row 3 of square table A145080.
 * @author Gregory Morse
 */
public class A145083 extends LambdaSequence {
  /** Construct the sequence. */
  public A145083() {
    this(new CoupledRowEgfs());
  }

  private A145083(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(false, 3, Math.toIntExact(n)));
  }
}
