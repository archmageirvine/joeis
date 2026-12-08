package irvine.oeis.a112;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A112049 a(n) = position of A112046(n) in A000040.
 * @author Gregory Morse
 */
public class A112049 extends LambdaSequence {

  private static final Fast PRIME = new Fast();

  /** Construct the sequence. */
  public A112049() {
    super(1, n -> Z.valueOf(rank(Z.valueOf(n).multiply2().add(1))));
  }

  private static long rank(final Z m) {
    long p = 2;
    long rank = 1;
    // Multiplicativity rules out a composite first nonresidue or zero.
    while (Z.valueOf(p).jacobi(m) == 1) {
      p = PRIME.nextPrime(p);
      ++rank;
    }
    return rank;
  }
}
