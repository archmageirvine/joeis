package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.a141.A141468;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163400 Number of bits in binary expansion of n-th nonprime.
 * @author Gregory Morse
 */
public class A163400 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163400() {
    super(1, new A141468(), n -> Z.valueOf(Math.max(1, n.bitLength())));
  }
}
