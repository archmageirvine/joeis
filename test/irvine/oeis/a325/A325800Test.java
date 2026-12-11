package irvine.oeis.a325;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the complete-prefix enumeration with direct subset sums.
 * @author Gregory Morse
 */
public class A325800Test extends TestCase {

  public void testEnumeration() {
    final A325800 seq = new A325800();
    for (long n = 1; n <= 2000; ++n) {
      final FactorSequence fs = Jaguar.factor(n);
      Set<Long> sums = new HashSet<>();
      sums.add(0L);
      long weight = 0;
      for (final Z p : fs.toZArray()) {
        final long part = Functions.PRIME_PI.l(p.longValueExact());
        for (int j = 0; j < fs.getExponent(p); ++j) {
          final Set<Long> extended = new HashSet<>(sums);
          for (final long s : sums) {
            extended.add(s + part);
          }
          sums = extended;
          weight += part;
        }
      }
      if (sums.size() == weight) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(2000)) > 0);
  }
}
