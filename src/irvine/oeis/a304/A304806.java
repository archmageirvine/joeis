package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304806 Solution (b(n)) of the complementary equation a(n) = b(n) + b(5n) ; see Comments.
 * @author Gregory Morse
 */
public class A304806 extends ComplementSequence {

  /** Construct the sequence. */
  public A304806() {
    super(0, Z.ONE, new A304805());
  }
}
