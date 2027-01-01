package irvine.oeis.a390;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A390361 Numbers k such that the first sums of 1-prepended prime indices of k are all distinct. Positions of strict rows in A390308.
 * @author Gregory Morse
 */
public class A390361 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A390361() {
    super(true, p -> {
      final Set<Integer> sums = new HashSet<>();
      int prev = 1;
      for (int i = p.length - 1; i >= 0; --i) {
        if (!sums.add(prev + p[i])) {
          return false;
        }
        prev = p[i];
      }
      return true;
    });
  }
}
