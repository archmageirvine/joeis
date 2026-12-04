package irvine.oeis.a108;

import irvine.oeis.PrependSequence;
import irvine.oeis.a111.A111745;

/**
 * A108546 Lexicographically earliest permutation of primes such that for n&gt;1 forms 4*k+1 and 4*k+3 alternate.
 * @author Gregory Morse
 */
public class A108546 extends PrependSequence {

  /** Construct the sequence. */
  public A108546() {
    super(1, new A111745(), 2);
  }
}
