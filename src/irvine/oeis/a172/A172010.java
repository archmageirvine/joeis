package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a142.A142458;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A172010 a(n) = 2*A142458(2*n, n)/(n+1).
 * @author Gregory Morse
 */
public class A172010 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172010() {
    super(1, new FilterIndexSequence(1, new A142458(), 1, n -> Z.valueOf(2L * n * n)),
      (n, v) -> v.multiply(2).divide(n + 1L));
  }
}
