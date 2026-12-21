package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304810 Solution (b(n)) of the complementary equation a(n) = b(2n) + b(4n) ; see Comments.
 * @author Gregory Morse
 */
public class A304810 extends ComplementSequence {

  /** Construct the sequence. */
  public A304810() {
    super(0, Z.ONE, new A304809());
  }
}
