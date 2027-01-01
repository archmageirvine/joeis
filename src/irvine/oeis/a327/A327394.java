package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.a378.A378442;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A327394 Number of stable divisors of n.
 * @author Gregory Morse
 */
public class A327394 extends DivisorFoldSequence {

  private A327394(final A378442 s) {
    super(1, Z.ZERO, Z::add, (n, d) -> s.a(d));
  }

  /** Construct the sequence. */
  public A327394() {
    this(new A378442());
  }
}
