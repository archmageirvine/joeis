package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A369863 Inert rational primes in the field Q(sqrt(-21)).
 * @author Gregory Morse
 */
public class A369863 extends FilterSequence {

  /** Construct the sequence. */
  public A369863() {
    super(1, new LambdaSequence(3, Z::valueOf), n ->
      n.abs().isProbablePrime() && Functions.JACOBI.z(Z.valueOf(-21), n).equals(Z.valueOf(-1)));
  }
}
