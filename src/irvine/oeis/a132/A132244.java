package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001097;

/**
 * A132244 Twin primes congruent to {11, 13, 17, 19} mod 30.
 * @author Gregory Morse
 */
public class A132244 extends FilterSequence {

  /** Construct the sequence. */
  public A132244() {
    super(1, new A001097(), p -> {
      final long r = p.mod(30);
      return r == 11 || r == 13 || r == 17 || r == 19;
    });
  }
}
