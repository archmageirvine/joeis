package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A371448 Numbers such that (1) the product of prime indices is squarefree, and (2) the binary indices of prime indices cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A371448 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A371448() {
    super(true, p -> A371447.covers(p) && Functions.MOBIUS.i(product(p)) != 0);
  }
}
