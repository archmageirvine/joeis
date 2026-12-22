package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A178570 Numbers k such that prime(k+1) == 1 (mod (prime(k+2) - prime(k))).
 * @author Gregory Morse
 */
public class A178570 extends FilterSequence {

  /** Construct the sequence. */
  public A178570() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n.add(1)).mod(Functions.PRIME.z(n.add(2))
        .subtract(Functions.PRIME.z(n))).equals(Z.valueOf(1)));
  }
}
