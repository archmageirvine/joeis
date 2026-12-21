package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115899 Numbers k such that phi(k) + prime(k) is a palindrome.
 * @author Gregory Morse
 */
public class A115899 extends FilterSequence {

  /** Construct the sequence. */
  public A115899() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.REVERSE.z(10, Functions.PHI.z(n).add(Functions.PRIME.z(n))).equals(Functions.PHI.z(n)
        .add(Functions.PRIME.z(n))));
  }
}
