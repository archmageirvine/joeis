package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A320699 Numbers whose product of prime indices is a nonprime prime power (A246547).
 * @author Gregory Morse
 */
public class A320699 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A320699() {
    super(false, p -> Functions.OMEGA.i(product(p)) == 1 && Functions.BIG_OMEGA.i(product(p)) > 1);
  }
}
