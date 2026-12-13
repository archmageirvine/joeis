package irvine.oeis.a163;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000695;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163483 Row 0 of A163359 (column 0 of A163357).
 * @author Gregory Morse
 */
public class A163483 extends SimpleTransformSequence {

  private static final DirectSequence HILBERT = new A163355();

  /** Construct the sequence. */
  public A163483() {
    super(new A000695(), v -> HILBERT.a(v.multiply2()));
  }
}
