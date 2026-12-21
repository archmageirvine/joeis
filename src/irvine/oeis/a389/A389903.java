package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.a059.A059893;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389903 a(n) = min(n, A059893(n)), where A059893 reverses the order of all but the most significant bit in binary expansion of n.
 * @author Gregory Morse
 */
public class A389903 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389903() {
    super(1, new A059893(), (n, v) -> Z.valueOf(n).min(v));
  }
}
