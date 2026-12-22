package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A107380 Numbers k such that (k + prime(k)) and (k+1 + prime(k+1)) are divisible by 11.
 * @author Gregory Morse
 */
public class A107380 extends FilterSequence {

  /** Construct the sequence. */
  public A107380() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).add(n).mod(Z.valueOf(11)).add(Functions.PRIME.z(n.add(1)).add(n).add(1)
        .mod(Z.valueOf(11))).equals(Z.valueOf(0)));
  }
}
