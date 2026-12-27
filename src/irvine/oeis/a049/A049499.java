package irvine.oeis.a049;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A049499 A finite sequence of primes: the primes 671353+4^k for k=1, 2, 3, 4, 5, 6, 7, 8, 9.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A049499 extends FiniteSequence {

  /** Construct the sequence. */
  public A049499() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 9; ++k) {
      add(Z.valueOf(671353 + (1 << (2 * k))));
    }
  }
}
