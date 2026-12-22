package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A258913 a(n) is the sum of all numbers k for which sigma(k) = n.
 * @author Gregory Morse
 */
public class A258913 extends LambdaSequence {

  /** Construct the sequence. */
  public A258913() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> (Functions.SIGMA.z(1,
        Z.valueOf(k)).equals(Z.valueOf(n)) ? Z.ONE : Z.ZERO).multiply(k)));
  }
}
