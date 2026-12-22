package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A166112 Numbers n with property that n + 2^n == 0 (mod 17).
 * @author Gregory Morse
 */
public class A166112 extends FilterSequence {

  /** Construct the sequence. */
  public A166112() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(Z.valueOf(2).pow(n)).mod(Z.valueOf(17)).equals(Z.valueOf(0)));
  }
}
