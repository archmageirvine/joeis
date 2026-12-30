package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131654 Difference mod 10 of successive digits of Pi.
 * @author Gregory Morse
 */
public class A131654 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131654() {
    super(0, new DifferenceSequence(new A000796()), d -> d.mod(Z.TEN));
  }
}
