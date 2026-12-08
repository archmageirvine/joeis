package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.a252.A252867;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303597 Number of bits in binary representation of A252867.
 * @author Gregory Morse
 */
public class A303597 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303597() {
    super(new A252867(), v -> Z.valueOf(v.bitLength()));
  }
}
