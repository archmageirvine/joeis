package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145086 Row 0 of square table A145085.
 * @author Gregory Morse
 */
public class A145086 extends LambdaSequence {
  /** Construct the sequence. */
  public A145086() {
    this(new CoupledRowEgfs());
  }

  private A145086(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(true, 0, Math.toIntExact(n)));
  }
}
