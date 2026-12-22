package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A259172 Numbers in A259145 that are neither prime nor semiprime.
 * @author Gregory Morse
 */
public class A259172 extends FilterSequence {

  /** Construct the sequence. */
  public A259172() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(2).subtract(Functions.PHI.z(n)).isProbablePrime() && (Functions.OMEGA.z(n)
        .compareTo(Z.valueOf(2)) > 0));
  }
}
