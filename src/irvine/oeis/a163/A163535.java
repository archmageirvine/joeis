package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163535 The absolute direction (0=east, 1=south, 2=west, 3=north) of the Peano curve A163336 at point n.
 * @author Gregory Morse
 */
public class A163535 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163535() {
    super(new A163534(), v -> Z.FIVE.subtract(v).and(Z.THREE));
  }
}
