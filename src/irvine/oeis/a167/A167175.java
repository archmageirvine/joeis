package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A167175 Numbers with a nonprime number of prime divisors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A167175 extends FilterSequence {

  /** Construct the sequence. */
  public A167175() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Functions.BIG_OMEGA.z(n).isProbablePrime());
  }
}
