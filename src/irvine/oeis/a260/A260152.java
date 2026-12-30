package irvine.oeis.a260;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A260152 a(n) is the number of distinct sums s + t where s, t are divisors of n.
 * @author Gregory Morse
 */
public class A260152 extends LambdaSequence {

  /** Construct the sequence. */
  public A260152() {
    super(1, n -> {
      final HashSet<Z> sums = new HashSet<>();
      final Z[] d = Jaguar.factor(n).divisors();
      for (int j = 0; j < d.length; ++j) {
        for (int i = 0; i <= j; ++i) {
          sums.add(d[i].add(d[j]));
        }
      }
      return Z.valueOf(sums.size());
    });
  }
}
