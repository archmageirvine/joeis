package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a258.A258851;
import java.util.HashSet;

/**
 * A322986 Number of distinct values obtained when the pi-based arithmetic derivative (A258851) is applied to the divisors of n.
 * @author Gregory Morse
 */
public class A322986 extends LambdaSequence {

  /** Construct the sequence. */
  public A322986() {
    super(1, n -> {
      final A258851 derivative = new A258851();
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        values.add(derivative.a(d));
      }
      return Z.valueOf(values.size());
    });
  }
}
