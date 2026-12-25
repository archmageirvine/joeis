package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A343901 a(n) is the number of primes p such that (p-1)|A000010(n).
 * @author Gregory Morse
 */
public class A343901 extends LambdaSequence {

  /** Construct the sequence. */
  public A343901() {
    super(1, n -> DivisorAggregate.sum(Functions.PHI.z(n), d -> d.add(1).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
