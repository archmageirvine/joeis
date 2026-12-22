package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A211410 Chen triprimes, triprimes (A014612) m such that m+2 is either prime or semiprime.
 * @author Gregory Morse
 */
public class A211410 extends FilterSequence {

  /** Construct the sequence. */
  public A211410() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(3)) && (Functions.BIG_OMEGA.z(n.add(2))
        .compareTo(Z.valueOf(3)) < 0));
  }
}
