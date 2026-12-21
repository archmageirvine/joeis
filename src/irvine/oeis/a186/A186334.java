package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A186334 A transform of the Catalan numbers.
 * @author Gregory Morse
 */
public class A186334 extends LambdaSequence {

  /** Construct the sequence. */
  public A186334() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Integers.SINGLETON.sum(0, n,
        j -> Functions.BINOMIAL.z(Z.valueOf(k).subtract(j), Z.valueOf(n).subtract(k).subtract(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j))).multiply((Z.valueOf(n).subtract(k)
        .subtract(j).compareTo(Z.ZERO) >= 0) ? Functions.CATALAN.z(Z.valueOf(n).subtract(k)
        .subtract(j)) : Z.ZERO))));
  }
}
