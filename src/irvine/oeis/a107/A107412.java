package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A107412 Numbers n such that (n + prime(n)) and (n+1 + prime(n+1)) are divisible by 9.
 * @author Gregory Morse
 */
public class A107412 extends FilterSequence {

  /** Construct the sequence. */
  public A107412() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).add(n).mod(Z.valueOf(9)).add(Functions.PRIME.z(n.add(1)).add(n).add(1)
        .mod(Z.valueOf(9))).equals(Z.valueOf(0)));
  }
}
