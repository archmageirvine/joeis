package irvine.oeis.a079;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A079042 Numbers n in which the first k digits of n form an integer divisible by k^2, for k = 1, 2, ..., m, where m is the number of digits in n.
 * @author Georg Fischer
 */
public class A079042 extends FiniteSequence {

  /** Construct the sequence. */
  public A079042() {
    super(1, FINITE, new Z[0]);
    List<Z> prefixes = new ArrayList<>();
    prefixes.add(Z.ZERO);
    for (long k = 1; !prefixes.isEmpty(); ++k) {
      final List<Z> next = new ArrayList<>();
      for (final Z prefix : prefixes) {
        for (int d = k == 1 ? 1 : 0; d < 10; ++d) {
          final Z v = prefix.multiply(10).add(d);
          if (v.mod(k * k) == 0) {
            next.add(v);
            add(v);
          }
        }
      }
      prefixes = next;
    }
  }
}
