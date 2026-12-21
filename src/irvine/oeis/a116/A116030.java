package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116030 sigma(n) - phi(n) is a palindrome greater than 2.
 * @author Gregory Morse
 */
public class A116030 extends FilterSequence {

  /** Construct the sequence. */
  public A116030() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.REVERSE.z(10, Functions.SIGMA.z(1, n)
        .subtract(Functions.PHI.z(n))).equals(Functions.SIGMA.z(1, n)
        .subtract(Functions.PHI.z(n))) && (Functions.SIGMA.z(1, n).subtract(Functions.PHI.z(n))
        .compareTo(Z.valueOf(2)) > 0));
  }
}
