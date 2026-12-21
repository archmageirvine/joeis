package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A304804 Solution (b(n)) of the complementary equation a(n) = b(n) + b(4n) ; see Comments.
 * @author Gregory Morse
 */
public class A304804 extends ComplementSequence {

  /** Construct the sequence. */
  public A304804() {
    super(0, Z.ONE, new A304803());
  }
}
