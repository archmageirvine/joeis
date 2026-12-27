package irvine.oeis.a137;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137464 Concatenation of n and a list of the divisors of n.
 * @author Gregory Morse
 */
public class A137464 extends LambdaSequence {

  /** Construct the sequence. */
  public A137464() {
    super(1, n -> {
      final StringBuilder sb = new StringBuilder(n.toString());
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        sb.append(d);
      }
      return new Z(sb);
    });
  }
}
