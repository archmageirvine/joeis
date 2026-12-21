package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A353072 Numbers k such that nextprime(k)-k is a positive square.
 * @author Gregory Morse
 */
public class A353072 extends FilterSequence {

  /** Construct the sequence. */
  public A353072() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.NEXT_PRIME.z(n).subtract(n).compareTo(Z.valueOf(0)) > 0) && Functions.NEXT_PRIME.z(n)
        .subtract(n).isSquare());
  }
}
