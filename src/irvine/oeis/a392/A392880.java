package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A392880 Number of iterations of A392879 needed to reach its fixed point.
 * @author Gregory Morse
 */
public class A392880 extends LambdaSequence {

  private static final DirectSequence CARRY = new A392879();

  /** Construct the sequence. */
  public A392880() {
    super(1, A392880::steps);
  }

  private static Z steps(final long n) {
    Z v = Z.valueOf(n);
    long steps = 0;
    Z w;
    while (!(w = CARRY.a(v)).equals(v)) {
      // Each carry strictly decreases the number of prime factors.
      v = w;
      ++steps;
    }
    return Z.valueOf(steps);
  }
}
