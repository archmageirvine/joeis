package irvine.oeis.a375;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A375650 a(n) is the cardinality of the sumset of the Collatz trajectory of n.
 * @author Gregory Morse
 */
public class A375650 extends CollatzStatistic {

  /** Construct the sequence. */
  public A375650() {
    super(orbit -> {
      final Set<Z> sums = new HashSet<>();
      for (int i = 0; i < orbit.size(); ++i) {
        for (int j = 0; j <= i; ++j) {
          sums.add(orbit.get(i).add(orbit.get(j)));
        }
      }
      return Z.valueOf(sums.size());
    });
  }
}
