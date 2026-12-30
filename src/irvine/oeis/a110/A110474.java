package irvine.oeis.a110;

import irvine.math.predicate.Predicates;
import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A110474 Numbers whose binary representation has a block of exactly a nontrivial triangular number of zeros.
 * @author Gregory Morse
 */
public class A110474 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A110474() {
    super(runs -> {
      for (int k = 1; k < runs.length; k += 2) {
        if (runs[k] > 1 && Predicates.TRIANGULAR.is(runs[k])) {
          return true;
        }
      }
      return false;
    });
  }
}
