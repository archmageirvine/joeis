package irvine.oeis.a354;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a050.A050289;

/**
 * A354708 a(n) is the number of 9-digit zeroless pandigital numbers that are divisible by 3^n.
 * @author Georg Fischer
 */
public class A354708 extends FiniteSequence {

  /** Construct the sequence. */
  public A354708() {
    super(0, FINITE, new Z[0]);
    final List<Z> counts = new ArrayList<>();
    final A050289 seq = new A050289();
    for (Z n; (n = seq.next()) != null; ) {
      if (n.compareTo(Z.valueOf(1000000000)) >= 0) {
        break;
      }
      final int v = Functions.VALUATION.i(n.longValueExact(), 3);
      for (int k = 0; k <= v; ++k) {
        if (counts.size() == k) {
          counts.add(Z.ZERO);
        }
        counts.set(k, counts.get(k).add(1));
      }
    }
    for (final Z count : counts) {
      add(count);
    }
    add(Z.ZERO);
  }
}
