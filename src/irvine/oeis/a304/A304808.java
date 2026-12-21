package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304808 Solution (b(n)) of the complementary equation a(n) = b(2n) + b(3n) ; see Comments.
 * @author Gregory Morse
 */
public class A304808 extends ComplementSequence {

  /** Construct the sequence. */
  public A304808() {
    super(0, Z.ONE, new A304807());
  }
}
