package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A320700 Odd numbers whose product of prime indices is a nonprime prime power (A246547).
 * @author Gregory Morse
 */
public class A320700 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A320700() {
    super(false, p -> p[p.length - 1] > 1 && Functions.OMEGA.i(product(p)) == 1 && Functions.BIG_OMEGA.i(product(p)) > 1);
  }
}
