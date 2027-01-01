package irvine.oeis.a330;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330757 Let d(1) &lt; d(2) &lt; ... &lt; d(q) denote the divisors of n; a(n) is the number of elements of the set { d(1)/d(2), d(2)/d(3), ..., d(q-1)/d(q) }.
 * @author Gregory Morse
 */
public class A330757 extends LambdaSequence {

  /** Construct the sequence. */
  public A330757() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      final HashSet<Q> ratios = new HashSet<>();
      for (int k = 1; k < d.length; ++k) {
        ratios.add(new Q(d[k - 1], d[k]));
      }
      return Z.valueOf(ratios.size());
    });
  }
}
