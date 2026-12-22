package irvine.oeis.a401;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401091 Total number of (non-null) connected induced subgraphs in all labeled trees on n vertices.
 * @author Gregory Morse
 */
public class A401091 extends LambdaSequence {

  /** Construct the sequence. */
  public A401091() {
    super(1, n -> n == 1 ? Z.ONE : Z.valueOf(n).pow(n - 2)
      .add(Integers.SINGLETON.sum(1, n - 1, k -> Binomial.binomial(n, k)
        .multiply(Z.valueOf(k).pow(k - 1)).multiply(Z.valueOf(n).pow(n - k - 1)))));
  }
}
