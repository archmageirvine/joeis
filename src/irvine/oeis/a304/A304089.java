package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304089 Binary weight of A304083.
 * @author Gregory Morse
 */
public class A304089 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304089() {
    super(0, new A304083(), k -> Z.valueOf(k.bitCount()));
  }
}
