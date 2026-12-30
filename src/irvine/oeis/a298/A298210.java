package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A298210
 * @author Gregory Morse
 */
public class A298210 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param x first solution, x coordinate
   * @param y first solution, y coordinate
   */
  protected A298210(final long x, final long y) {
    super(1, n -> {
      long u = 0;
      long v = y % n;
      long k = 1;
      while (v != 0) {
        final long t = Math.floorMod(2 * x * v - u, n);
        u = v;
        v = t;
        ++k;
      }
      return Z.valueOf(k);
    });
  }

  /** Construct the sequence. */
  public A298210() {
    this(3, 2);
  }
}
