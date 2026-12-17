package irvine.oeis.a238;

import irvine.math.q.Q;
import irvine.oeis.a235.A235123;

/**
 * A238409 The (rounded) augmented Zagreb index of the rooted tree with Matula number n (n &gt;= 3).
 * @author Gregory Morse
 */
public class A238409 extends A235123 {

  /** Construct the sequence. */
  public A238409() {
    super(3, (x, y) -> new Q(x * y, x + y - 2).pow(6));
  }
}
