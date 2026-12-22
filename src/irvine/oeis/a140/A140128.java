package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A140128 A positive integer k is included if d(d(k)) = d(d(k+1)), where d(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A140128 extends FilterSequence {

  /** Construct the sequence. */
  public A140128() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, Functions.SIGMA.z(0, n)).equals(Functions.SIGMA.z(0, Functions.SIGMA.z(0, n
        .add(1)))));
  }
}
