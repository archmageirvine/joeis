package irvine.oeis.a122;

import irvine.oeis.Combiner;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.a002.A002110;
import irvine.oeis.a101.A101695;

/**
 * A122942 Partial product of n-th n-almost prime (A101695) divided by product of the first n primes, rounded down.
 * @author Gregory Morse
 */
public class A122942 extends Combiner {

  /** Construct the sequence. */
  public A122942() {
    super(1, new PartialProductSequence(new A101695()), new A002110().skip(), DIVIDE);
  }
}
