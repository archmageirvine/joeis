package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A346659 Primes that are not of the form p*q +- 2 where p and q are primes (not necessarily distinct).
 * @author Gregory Morse
 */
public class A346659 extends FilterSequence {

  /** Construct the sequence. */
  public A346659() {
    super(1, new LambdaSequence(3, Z::valueOf), n ->
      n.isProbablePrime() && !Functions.BIG_OMEGA.z(n
        .subtract(2)).equals(Z.valueOf(2)) && !Functions.BIG_OMEGA.z(n.add(2)).equals(Z.valueOf(2)));
  }
}
