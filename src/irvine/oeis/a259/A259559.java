package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A259559 Numbers n such that prime(n)-1 and prime(n+1)-1 have the same number of prime factors, including repeats.
 * @author Gregory Morse
 */
public class A259559 extends FilterSequence {

  /** Construct the sequence. */
  public A259559() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(Functions.PRIME.z(n)
        .subtract(1)).equals(Functions.BIG_OMEGA.z(Functions.PRIME.z(n.add(1)).subtract(1))));
  }
}
