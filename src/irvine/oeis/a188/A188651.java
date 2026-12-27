package irvine.oeis.a188;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.a034.A034961;

/**
 * A188651 Products of two primes (i.e., "semiprimes") that are the sum of three consecutive primes.
 * @author Gregory Morse
 */
public class A188651 extends IntersectionSequence {

  /** Construct the sequence. */
  public A188651() {
    super(new A034961(), new A001358());
  }
}
