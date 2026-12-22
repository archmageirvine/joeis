package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A158337 Composite numbers k such that k - (number of prime factors of k, counted with multiplicity) is a prime.
 * @author Gregory Morse
 */
public class A158337 extends FilterSequence {

  /** Construct the sequence. */
  public A158337() {
    super(1, new LambdaSequence(4, Z::valueOf), n -> (!n.isProbablePrime()) && n.subtract(Functions.BIG_OMEGA.z(n)).isProbablePrime());
  }
}
