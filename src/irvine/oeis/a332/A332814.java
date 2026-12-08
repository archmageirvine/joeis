package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A332814 a(n) is -1, 0, or +1 such that a(n) == A156552(n) (mod 3).
 * @author Gregory Morse
 */
public class A332814 extends LambdaSequence {

  /** Construct the sequence. */
  public A332814() {
    super(1, n -> Z.valueOf((DoudnaTree.rank(Z.valueOf(n)).mod(3) + 1) % 3 - 1));
  }
}
