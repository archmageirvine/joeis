package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145084 Row 4 of square table A145080.
 * @author Gregory Morse
 */
public class A145084 extends LambdaSequence {
  /** Construct the sequence. */
  public A145084() {
    this(new CoupledRowEgfs());
  }

  private A145084(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(false, 4, Math.toIntExact(n)));
  }
}
