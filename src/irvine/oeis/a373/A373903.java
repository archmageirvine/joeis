package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A373903 Numbers k such that k^2 - 1 has fewer divisors than k^2 + 1.
 * @author Gregory Morse
 */
public class A373903 extends FilterSequence {

  /** Construct the sequence. */
  public A373903() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      Functions.SIGMA.z(0, n.square().subtract(1)).compareTo(Functions.SIGMA.z(0, n.square().add(1))) < 0);
  }
}
