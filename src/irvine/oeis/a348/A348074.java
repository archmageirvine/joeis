package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.a035.A035327;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A348074 a(n) = A035327(n) if n is even, 3n + 1 if n is odd.
 * @author Gregory Morse
 */
public class A348074 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A348074() {
    super(0, new A035327(), (n, v) -> (n & 1) == 0 ? v : Z.valueOf(3L * n + 1));
  }
}
