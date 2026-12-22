package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A309621 Numbers k such that the number of divisors of k is equal to the number of power-of-two-divisors of the sum of divisors of k.
 * @author Gregory Morse
 */
public class A309621 extends FilterSequence {

  /** Construct the sequence. */
  public A309621() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).equals(Functions.VALUATION.z(Functions.SIGMA.z(1, n), Z.valueOf(2)).add(1)));
  }
}
