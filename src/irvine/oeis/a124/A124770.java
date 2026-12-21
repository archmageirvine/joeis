package irvine.oeis.a124;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A124770 Number of distinct nonempty subsequences for compositions in standard order.
 * @author Gregory Morse
 */
public class A124770 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124770() {
    super(0, 0, p -> {
      final Set<Z> words = new HashSet<>();
      for (int j = 0; j < p.length; ++j) {
        Z rank = Z.ZERO;
        for (int k = j; k < p.length; ++k) {
          rank = rank.multiply2().add(1).shiftLeft(p[k] - 1);
          words.add(rank);
        }
      }
      return Z.valueOf(words.size());
    });
  }
}
