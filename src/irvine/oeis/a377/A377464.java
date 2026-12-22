package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A377464 Number of connected pairs of subsets of [n] with each being a different size.
 * @author Gregory Morse
 */
public class A377464 extends LambdaSequence {

  /** Construct the sequence. */
  public A377464() {
    super(0, n ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(2).longValueExact(),
        i -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i))
        .multiply(Integers.SINGLETON.sum(Z.valueOf(i).add(1).longValueExact(), Z.valueOf(n)
        .subtract(1).longValueExact(), j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))
        .subtract(Functions.BINOMIAL.z(Z.valueOf(i), Z.valueOf(n).subtract(j)))))));
  }
}
