package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303780 Binary weight of A303775(n).
 * @author Gregory Morse
 */
public class A303780 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303780() {
    super(0, new A303775(), k -> Z.valueOf(k.bitCount()));
  }
}
