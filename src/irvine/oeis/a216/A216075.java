package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A216075 Numbers n such that 2*prime(n) - prime(n+1) is prime.
 * @author Gregory Morse
 */
public class A216075 extends FilterSequence {

  /** Construct the sequence. */
  public A216075() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(2).subtract(Functions.PRIME.z(n.add(1))).isProbablePrime());
  }
}
