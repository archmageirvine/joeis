package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A123074 Number of ordered triples of primes (p,q,r) such that pqr = n.
 * @author Gregory Morse
 */
public class A123074 extends LambdaSequence {

  /** Construct the sequence. */
  public A123074() {
    super(1, n ->
      Z.THREE.equals(Functions.BIG_OMEGA.z(n)) ? Functions.BINOMIAL.z(Functions.OMEGA.z(n).add(1),
        Z.TWO) : Z.ZERO);
  }
}
