package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304816 Solution (b(n)) of the complementary equation a(n) = b(4n) + b(5n); see Comments.
 * @author Gregory Morse
 */
public class A304816 extends ComplementSequence {

  /** Construct the sequence. */
  public A304816() {
    super(0, Z.ONE, new A304815());
  }
}
