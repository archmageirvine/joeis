package irvine.oeis.a286;

import irvine.oeis.a237.A237048;

/**
 * A286000 A table of partitions into consecutive parts (see Comments lines for definition).
 * @author Gregory Morse
 */
public class A286000 extends A237048 {

  @Override
  protected long t(final long n, final long k) {
    final long d = n - k * (k + 1) / 2;
    return d / k + k - d % k;
  }
}
