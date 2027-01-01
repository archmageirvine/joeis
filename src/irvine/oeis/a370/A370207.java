package irvine.oeis.a370;

import irvine.math.z.Z;

/**
 * A370207 Number T(n,k) of unordered pairs of partitions of n with exactly k common parts; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A370207 extends A370005 {

  @Override
  protected Z count(final Z ordered, final Z diagonal) {
    return ordered.add(diagonal).divide2();
  }
}
