package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A141274 Composite numbers k such that k+1 is prime and the index in the composites is also prime.
 * @author Gregory Morse
 */
public class A141274 extends FilterSequence {

  /** Construct the sequence. */
  public A141274() {
    super(1, new LambdaSequence(4, Z::valueOf), n ->
      (!n.isProbablePrime()) && n.add(1).isProbablePrime() && n.subtract(Functions.PRIME_PI.z(n))
        .subtract(2).isProbablePrime());
  }
}
