package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A156734 Square array read by antidiagonals up. T(n,k) = if k divides n then +1 else -1.
 * @author Gregory Morse
 */
public class A156734 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A156734() {
    super(1, 1, 1, 1, (n, k) -> n % k == 0 ? Z.ONE : Z.NEG_ONE);
  }
}
