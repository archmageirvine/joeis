package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A259558 Numbers n such that prime(n)-1 and prime(n+1)-1 have the same number of distinct prime factors.
 * @author Gregory Morse
 */
public class A259558 extends FilterSequence {

  /** Construct the sequence. */
  public A259558() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(Functions.PRIME.z(n).subtract(1)).equals(Functions.OMEGA.z(Functions.PRIME.z(n
        .add(1)).subtract(1))));
  }
}
