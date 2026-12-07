package irvine.oeis.a354;

import irvine.oeis.FilterSequence;

/**
 * A354160 Products of exactly two distinct primes in A090252, in order of appearance.
 * @author Gregory Morse
 */
public class A354160 extends FilterSequence {

  /** Construct the sequence. */
  public A354160() {
    super(1, new A354165(), k -> !k.isSquare() && SEMIPRIME.test(k));
  }
}
