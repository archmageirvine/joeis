package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304800 Solution (b(n)) of the complementary equation a(n) = b(n) + b(2n); see Comments.
 * @author Gregory Morse
 */
public class A304800 extends ComplementSequence {

  /** Construct the sequence. */
  public A304800() {
    super(0, Z.ONE, new A304799());
  }
}
