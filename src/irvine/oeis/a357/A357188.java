package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357188 Numbers with (WLOG adjacent) prime indices x &lt;= y such that the greatest prime factor of x is greater than the least prime factor of y.
 * @author Gregory Morse
 */
public class A357188 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357188() {
    super(false, p -> {
      int prev = 0;
      for (int k = p.length - 1; k >= 0; --k) {
        final int[] q = indices(p[k]);
        if (q.length > 0) {
          if (prev > q[q.length - 1]) {
            return true;
          }
          prev = q[0];
        }
      }
      return false;
    });
  }
}
