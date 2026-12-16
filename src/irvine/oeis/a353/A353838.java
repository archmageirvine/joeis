package irvine.oeis.a353;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A353838 Numbers whose prime indices have all distinct run-sums.
 * @author Gregory Morse
 */
public class A353838 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A353838() {
    super(true, p -> distinct(runSums(p)));
  }
}
