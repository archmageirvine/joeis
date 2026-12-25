package irvine.oeis.a145;

import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.CoupledRowEgfs;

/**
 * A145081 Row 1 of square table A145080; also equals row 1 of square table A145085.
 * @author Gregory Morse
 */
public class A145081 extends LambdaSequence {
  /** Construct the sequence. */
  public A145081() {
    this(new CoupledRowEgfs());
  }

  private A145081(final CoupledRowEgfs coefficients) {
    super(0, n -> coefficients.get(false, 1, Math.toIntExact(n)));
  }
}
