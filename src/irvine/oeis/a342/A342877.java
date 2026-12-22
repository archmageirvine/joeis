package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342877 a(n) = 1 if the average distance between consecutive first n primes is greater than that of the first n-1 primes, otherwise a(n) = 0, for n &gt; 2.
 * @author Gregory Morse
 */
public class A342877 extends LambdaSequence {

  /** Construct the sequence. */
  public A342877() {
    super(3, n ->
      (new Q(Functions.PRIME.z(n).subtract(2), Z.valueOf(n).subtract(1))
        .compareTo(new Q(Functions.PRIME.z(Z.valueOf(n).subtract(1)).subtract(2), Z.valueOf(n)
        .subtract(2))) > 0) ? Z.ONE : Z.ZERO);
  }
}
