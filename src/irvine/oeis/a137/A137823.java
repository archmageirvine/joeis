package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137823 Numbers occurring in A137822 : first differences of numbers n such that 3 | sum( Catalan(k), k=1..2n).
 * @author Gregory Morse
 */
public class A137823 extends LambdaSequence {

  /** Construct the sequence. */
  public A137823() {
    super(1, n -> Z.THREE.pow(2 * (n - 1) / 3 + 1).divide(4).add(n % 3 == 2 ? 2 : 1));
  }
}
