package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A376993 a(n) = A376992(n) - 10^(n-1).
 * @author Gregory Morse
 */
public class A376993 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A376993() {
    super(1, new A376992(), (n, v) -> v.subtract(Z.TEN.pow(n - 1)));
  }
}
