package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006881;

/**
 * A271101 Squarefree semiprimes (A006881) whose average prime factor is prime.
 * @author Gregory Morse
 */
public class A271101 extends FilterSequence {

  /** Construct the sequence. */
  public A271101() {
    super(1, new A006881(), n -> {
      final Z s = Functions.SOPF.z(n);
      return s.isEven() && s.divide2().isProbablePrime();
    });
  }
}
