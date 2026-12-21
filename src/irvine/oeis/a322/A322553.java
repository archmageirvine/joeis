package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322553 Odd numbers whose product of prime indices is a prime power.
 * @author Gregory Morse
 */
public class A322553 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A322553() {
    super(true, p -> p[p.length - 1] != 1 && Functions.OMEGA.i(product(p)) == 1);
  }
}
