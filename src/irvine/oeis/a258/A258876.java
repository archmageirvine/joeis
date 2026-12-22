package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A258876 Integers k such that both k and prime(k) have the same digital root.
 * @author Gregory Morse
 */
public class A258876 extends FilterSequence {

  /** Construct the sequence. */
  public A258876() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.mod(Z.valueOf(9)).equals(Functions.PRIME.z(n).mod(Z.valueOf(9))));
  }
}
