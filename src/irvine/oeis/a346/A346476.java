package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346476 a(n) = 2*n - A250469(n).
 * @author Gregory Morse
 */
public class A346476 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346476() {
    super(1, new A250469(), (n, v) -> Z.valueOf(2L * n).subtract(v));
  }
}
