package irvine.oeis.a362;

import irvine.math.z.InverseUnitary;
import irvine.oeis.a361.A361969;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362212 a(n) is the unique solution to A047994(x) = A361969(n).
 * @author Gregory Morse
 */
public class A362212 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362212() {
    super(1, new A361969(), n -> InverseUnitary.phi(n).first());
  }
}
