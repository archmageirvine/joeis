package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A178212 Nonsquarefree numbers divisible by exactly three distinct primes.
 * @author Gregory Morse
 */
public class A178212 extends FilterSequence {

  /** Construct the sequence. */
  public A178212() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).equals(Z.valueOf(3)) && (Functions.BIG_OMEGA.z(n).compareTo(Z.valueOf(3)) > 0));
  }
}
