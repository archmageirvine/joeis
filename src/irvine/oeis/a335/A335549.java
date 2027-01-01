package irvine.oeis.a335;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A335549 Number of normal patterns matched by the multiset of prime indices of n in weakly increasing order.
 * @author Gregory Morse
 */
public class A335549 extends LambdaSequence {

  /** Construct the sequence. */
  public A335549() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      // A pattern is a list of run lengths. Replace the old count ending in k.
      final Map<Integer, Z> ending = new HashMap<>();
      Z total = Z.ONE;
      for (final Z p : fs.toZArray()) {
        final Z prev = total;
        for (int k = 1; k <= fs.getExponent(p); ++k) {
          total = total.add(prev).subtract(ending.getOrDefault(k, Z.ZERO));
          ending.put(k, prev);
        }
      }
      return total;
    });
  }
}
