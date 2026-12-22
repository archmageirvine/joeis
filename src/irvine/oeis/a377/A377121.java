package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A377121 Numbers whose totient is refactorable.
 * @author Gregory Morse
 */
public class A377121 extends FilterSequence {

  /** Construct the sequence. */
  public A377121() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PHI.z(n).mod(Functions.SIGMA.z(0, Functions.PHI.z(n))).equals(Z.valueOf(0)));
  }
}
