package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a133.A133500;
import irvine.oeis.a287.A287877;

/**
 * A326733 Numbers which converge to 0 under repeated application of the powertrain map of A133500.
 * @author Gregory Morse
 */
public class A326733 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A326733() {
    super(1, 0, new PrependSequence(new A287877(), A133500.fixedPoint(Z.ZERO)), 0);
  }
}
