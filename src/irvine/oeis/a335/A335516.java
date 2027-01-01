package irvine.oeis.a335;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A335516 Number of normal patterns contiguously matched by the prime indices of n in increasing or decreasing order, counting multiplicity.
 * @author Gregory Morse
 */
public class A335516 extends LambdaSequence {

  /** Construct the sequence. */
  public A335516() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final Z[] primes = fs.toZArray();
      final Set<String> patterns = new HashSet<>();
      for (int i = 0; i < primes.length; ++i) {
        for (int k = 1; k <= fs.getExponent(primes[i]); ++k) {
          final StringBuilder runs = new StringBuilder().append((char) k);
          patterns.add(runs.toString());
          for (int j = i + 1; j < primes.length; ++j) {
            for (int h = 1; h <= fs.getExponent(primes[j]); ++h) {
              patterns.add(runs.toString() + (char) h);
            }
            runs.append((char) fs.getExponent(primes[j]));
          }
        }
      }
      return Z.valueOf(patterns.size() + 1L);
    });
  }
}
