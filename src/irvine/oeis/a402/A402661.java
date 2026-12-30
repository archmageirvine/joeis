package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;

/**
 * A402661 a(n) = Bernoulli(n, 1) * n# * (n + 1), where n# is the primorial A034386(n).
 * @author Gregory Morse
 */
public class A402661 extends LambdaSequence {

  /** Construct the sequence. */
  public A402661() {
    super(0, n -> (n == 1 ? Q.HALF : Functions.BERNOULLI.q(n)).multiply(Functions.PRIMORIAL.z(n)).multiply(n + 1).toZ());
  }
}
