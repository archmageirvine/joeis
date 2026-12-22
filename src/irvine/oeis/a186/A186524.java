package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A186524 Numbers n such that n == prime(n) (mod 7).
 * @author Gregory Morse
 */
public class A186524 extends FilterSequence {

  /** Construct the sequence. */
  public A186524() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.mod(Z.valueOf(7)).equals(Functions.PRIME.z(n).mod(Z.valueOf(7))));
  }
}
