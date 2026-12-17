package irvine.oeis.a238;

import irvine.math.q.Q;
import irvine.oeis.a235.A235123;

/**
 * A238408 The (rounded) 2nd modified Zagreb index of the rooted tree with Matula number n (n &gt;= 2).
 * @author Gregory Morse
 */
public class A238408 extends A235123 {

  /** Construct the sequence. */
  public A238408() {
    super(2, (x, y) -> new Q(1, x * y).square());
  }
}
