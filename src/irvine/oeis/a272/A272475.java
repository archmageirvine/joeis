package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A272475 Numbers n such that 2^n-1 and 3^n-1 are not coprime.
 * @author Gregory Morse
 */
public class A272475 extends FilterSequence {

  /** Construct the sequence. */
  public A272475() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !Functions.GCD.z(Z.valueOf(2).pow(n).subtract(1), Z.valueOf(3).pow(n)
        .subtract(1)).equals(Z.valueOf(1)));
  }
}
