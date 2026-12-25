package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145082 Row 2 of square table A145080.
 * @author Gregory Morse
 */
public class A145082 extends LambdaSequence {
  /** Construct the sequence. */
  public A145082() {
    this(new CoupledRowEgfs());
  }

  private A145082(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(false, 2, Math.toIntExact(n)));
  }
}
