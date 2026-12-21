package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304802 Solution (b(n)) of the complementary equation a(n) = b(n) + b(3n); see Comments.
 * @author Gregory Morse
 */
public class A304802 extends ComplementSequence {

  /** Construct the sequence. */
  public A304802() {
    super(0, Z.ONE, new A304801());
  }
}
