package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A193582 Persistence of n for sort-and-subtract (A193581).
 * @author Gregory Morse
 */
public class A193582 extends CachedSequence {

  /** Construct the sequence. */
  public A193582() {
    super(0, A193582::steps);
  }

  private static Z steps(Z n) {
    long count = 0;
    while (!n.isZero()) {
      n = n.subtract(Functions.DIGIT_SORT_ASCENDING.z(n));
      ++count;
    }
    return Z.valueOf(count);
  }
}
