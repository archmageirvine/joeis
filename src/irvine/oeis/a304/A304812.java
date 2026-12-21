package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304812 Solution (b(n)) of the complementary equation a(n) = b(2n) + b(5n); see Comments.
 * @author Gregory Morse
 */
public class A304812 extends ComplementSequence {

  /** Construct the sequence. */
  public A304812() {
    super(0, Z.ONE, new A304811());
  }
}
