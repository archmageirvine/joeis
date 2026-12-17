package irvine.oeis.a238;

import irvine.math.q.Q;
import irvine.oeis.a235.A235123;

/**
 * A238407 The (rounded) first geometric-arithmetic index of the rooted tree with Matula number n (n &gt;= 2).
 * @author Gregory Morse
 */
public class A238407 extends A235123 {

  /** Construct the sequence. */
  public A238407() {
    super(2, (x, y) -> new Q(4 * x * y, (x + y) * (x + y)));
  }
}
