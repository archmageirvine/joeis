package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.a252.A252867;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253589 Binary weight of A252867(n).
 * @author Gregory Morse
 */
public class A253589 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253589() {
    super(new A252867(), v -> Z.valueOf(v.bitCount()));
  }
}
