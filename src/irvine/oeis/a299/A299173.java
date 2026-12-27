package irvine.oeis.a299;

import irvine.oeis.a296.A296338;

/**
 * A299173 a(n) is the maximum number of squared consecutive positive integers into which the integer n can be partitioned.
 * @author Gregory Morse
 */
public class A299173 extends A296338 {

  @Override
  protected long update(final long count, final long length) {
    return Math.max(count, length);
  }
}
