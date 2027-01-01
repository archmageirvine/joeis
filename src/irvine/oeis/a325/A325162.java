package irvine.oeis.a325;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A325162 Squarefree numbers with no two prime indices differing by less than 3.
 * @author Gregory Morse
 */
public class A325162 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A325162() {
    super(true, p -> {
      for (int k = 1; k < p.length; ++k) {
        if (p[k - 1] - p[k] < 3) {
          return false;
        }
      }
      return true;
    });
  }
}
