package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A302593 Numbers whose prime indices are powers of a common prime number.
 * @author Gregory Morse
 */
public class A302593 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A302593() {
    super(true, p -> Functions.OMEGA.i(product(p)) <= 1);
  }
}
