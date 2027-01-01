package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277024 a(n) = A277023(n) - n^2.
 * @author Gregory Morse
 */
public class A277024 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A277024() {
    super(0, new A277023(), (n, v) -> v.subtract(Z.valueOf(n).square()));
  }
}
