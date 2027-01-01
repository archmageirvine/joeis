package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A228089 Integers k for which a sum k + bitcount(k) cannot be obtained as a sum k2 + bitcount(k2) for any other k2&lt;&gt;k.
 * @author Gregory Morse
 */
public class A228089 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A228089() {
    super(1, new A228088(), v -> Z.valueOf(A228086.preimage(v.longValueExact(), true)));
  }
}
