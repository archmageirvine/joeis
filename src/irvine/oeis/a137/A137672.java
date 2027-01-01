package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A137672 Number of ones in binary representation of A137671(n).
 * @author Gregory Morse
 */
public class A137672 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A137672() {
    super(1, new A137671(), n -> Z.valueOf(n.bitCount()));
  }
}
