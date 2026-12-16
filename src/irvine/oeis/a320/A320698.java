package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A320698 Numbers whose product of prime indices is a prime power (A246655).
 * @author Gregory Morse
 */
public class A320698 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A320698() {
    super(false, p -> Functions.OMEGA.i(product(p)) == 1);
  }
}
