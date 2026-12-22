package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A256246 Numbers n such that 2*n + prime(n) is a square.
 * @author Gregory Morse
 */
public class A256246 extends FilterSequence {

  /** Construct the sequence. */
  public A256246() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(2).add(Functions.PRIME.z(n)).isSquare());
  }
}
