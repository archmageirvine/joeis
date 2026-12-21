package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A108559 Numbers k such that k + prime(k) is divisible by 11.
 * @author Gregory Morse
 */
public class A108559 extends FilterSequence {

  /** Construct the sequence. */
  public A108559() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n).add(n).mod(Z.valueOf(11)).equals(Z.valueOf(0)));
  }
}
