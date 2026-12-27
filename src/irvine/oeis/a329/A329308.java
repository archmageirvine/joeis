package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329308 a(n) is the number of k with 1 &lt; k &lt; sqrt(n) such that n mod k^2 is prime.
 * @author Gregory Morse
 */
public class A329308 extends LambdaSequence {

  /** Construct the sequence. */
  public A329308() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Functions.SQRT.z(n).longValueExact(), j -> Z.valueOf(n).mod(Z.valueOf(j)
        .square()).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
