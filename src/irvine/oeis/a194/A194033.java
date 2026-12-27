package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A194033 Inverse permutation of A194032; contains every positive integer exactly once.
 * @author Gregory Morse
 */
public class A194033 extends LambdaSequence {

  /** Construct the sequence. */
  public A194033() {
    super(1, n -> {
      final Z x = Functions.SQRT.z(n);
      final Z y = Z.valueOf(n).subtract(x.square());
      final Z z = y.min(new Q(y, 2).add(1).floor());
      return Functions.BINOMIAL.z(x.add(z), Z.TWO).add(y).add(1);
    });
  }
}
