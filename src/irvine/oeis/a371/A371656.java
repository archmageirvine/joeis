package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A371656 Numbers k such that k - 2 and k + 2 have the same number of prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A371656 extends FilterSequence {

  /** Construct the sequence. */
  public A371656() {
    super(1, new LambdaSequence(3, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.subtract(2)).equals(Functions.BIG_OMEGA.z(n.add(2))));
  }
}
