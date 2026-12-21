package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304814 Solution (b(n)) of the complementary equation a(n) = b(3n) + b(5n); see Comments.
 * @author Gregory Morse
 */
public class A304814 extends ComplementSequence {

  /** Construct the sequence. */
  public A304814() {
    super(0, Z.ONE, new A304813());
  }
}
