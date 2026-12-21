package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A307341 Products of four primes, not all distinct.
 * @author Gregory Morse
 */
public class A307341 extends FilterSequence {

  /** Construct the sequence. */
  public A307341() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(4)) && (Functions.OMEGA.z(n).compareTo(Z.valueOf(4)) < 0));
  }
}
