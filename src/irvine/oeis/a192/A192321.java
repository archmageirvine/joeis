package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A192321 Semiprime numbers n such that n^2 + n + 1 is prime.
 * @author Gregory Morse
 */
public class A192321 extends FilterSequence {

  /** Construct the sequence. */
  public A192321() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && n.pow(2).add(n).add(1).isProbablePrime());
  }
}
