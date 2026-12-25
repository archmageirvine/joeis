package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145087 Row 2 of square table A145085.
 * @author Gregory Morse
 */
public class A145087 extends LambdaSequence {
  /** Construct the sequence. */
  public A145087() {
    this(new CoupledRowEgfs());
  }

  private A145087(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(true, 2, Math.toIntExact(n)));
  }
}
