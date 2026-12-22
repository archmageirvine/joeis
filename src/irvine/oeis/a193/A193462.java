package irvine.oeis.a193;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002522;
import irvine.oeis.a008.A008472;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A193462 Sum of the distinct prime divisors of n^2+1.
 * @author Gregory Morse
 */
public class A193462 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A193462() {
    super(0, DirectSequence.create(new A008472()), new A002522());
  }
}
