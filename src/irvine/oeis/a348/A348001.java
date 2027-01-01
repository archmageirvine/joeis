package irvine.oeis.a348;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348001 Number of distinct values obtained when the unitary totient function (A047994) is applied to the unitary divisors of n.
 * @author Gregory Morse
 */
public class A348001 extends LambdaSequence {

  protected A348001(final boolean sum) {
    super(1, n -> {
      final Set<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).makeUnitary().divisors()) {
        values.add(Jaguar.factor(d).unitaryPhi());
      }
      return sum ? values.stream().reduce(Z.ZERO, Z::add) : Z.valueOf(values.size());
    });
  }

  /** Construct the sequence. */
  public A348001() {
    this(false);
  }
}
