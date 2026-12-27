package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A125236 Numbers n for which the absolute value of the abundance of n^2 is a prime number.
 * @author Gregory Morse
 */
public class A125236 extends FilterSequence {

  /** Construct the sequence. */
  public A125236() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, n.square()).subtract(n.square().multiply(2)).abs().isProbablePrime());
  }
}
