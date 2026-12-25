package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145089 Row 4 of square table A145085.
 * @author Gregory Morse
 */
public class A145089 extends LambdaSequence {
  /** Construct the sequence. */
  public A145089() {
    this(new CoupledRowEgfs());
  }

  private A145089(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(true, 4, Math.toIntExact(n)));
  }
}
