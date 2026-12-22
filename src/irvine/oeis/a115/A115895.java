package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115895 Numbers k such that k + sigma(k) is a palindrome.
 * @author Gregory Morse
 */
public class A115895 extends FilterSequence {

  /** Construct the sequence. */
  public A115895() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.REVERSE.z(10, n.add(Functions.SIGMA.z(1, n))).equals(n.add(Functions.SIGMA.z(1, n))));
  }
}
