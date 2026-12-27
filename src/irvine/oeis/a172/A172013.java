package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a142.A142459;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A172013 a(n) = 6*A142459(2*n, n)/(n+1).
 * @author Gregory Morse
 */
public class A172013 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172013() {
    super(1, new FilterIndexSequence(1, new A142459(), 1, n -> Z.valueOf(2L * n * n)),
      (n, v) -> v.multiply(6).divide(n + 1L));
  }
}
