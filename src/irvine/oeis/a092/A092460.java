package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a000.A000110;

/**
 * A092460 Numbers that are not Bell numbers (A000110).
 * @author Gregory Morse
 */
public class A092460 extends ComplementSequence {

  /** Construct the sequence. */
  public A092460() {
    super(1, Z.ZERO, new A000110());
  }
}
