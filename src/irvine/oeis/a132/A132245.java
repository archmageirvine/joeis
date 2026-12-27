package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001097;

/**
 * A132245 Twin primes congruent to {1, 11, 13, 29} mod 30.
 * @author Gregory Morse
 */
public class A132245 extends FilterSequence {

  /** Construct the sequence. */
  public A132245() {
    super(1, new A001097(), p -> {
      final long r = p.mod(30);
      return r == 1 || r == 11 || r == 13 || r == 29;
    });
  }
}
