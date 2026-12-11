package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A274652 Sum of n-th antidiagonal of the square array A274528.
 * @author Gregory Morse
 */
public class A274652 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A274652() {
    super(0, (n, s) -> s[0].a(n + 1).subtract(Z.valueOf(n)).subtract(1),
      source(1, new A274530()));
  }
}
