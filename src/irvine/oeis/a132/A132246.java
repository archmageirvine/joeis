package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001097;

/**
 * A132246 Twin primes congruent to {1, 17, 19, 29} mod 30.
 * @author Gregory Morse
 */
public class A132246 extends FilterSequence {

  /** Construct the sequence. */
  public A132246() {
    super(1, new A001097(), p -> {
      final long r = p.mod(30);
      return r == 1 || r == 17 || r == 19 || r == 29;
    });
  }
}
