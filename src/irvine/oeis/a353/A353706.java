package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.a093.A093715;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353706 n appears in A093714 a(n) steps earlier than expected.
 * @author Gregory Morse
 */
public class A353706 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353706() {
    super(1, new A093715(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
