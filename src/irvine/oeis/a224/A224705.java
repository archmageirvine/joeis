package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A224705 Composite numbers n divisible by Omega(n)^2 (the square of the number of their prime factors, counted with multiplicity).
 * @author Gregory Morse
 */
public class A224705 extends FilterSequence {

  /** Construct the sequence. */
  public A224705() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      (!n.isProbablePrime()) && n.mod(Functions.BIG_OMEGA.z(n).pow(2)).equals(Z.valueOf(0)));
  }
}
