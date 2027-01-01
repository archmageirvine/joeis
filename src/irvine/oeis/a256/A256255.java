package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256255 Triangle read by rows: T(n,k) = 6*k + 1, n&gt;=0, 0&lt;=k&lt;=(2^n-1).
 * @author Gregory Morse
 */
public class A256255 extends LambdaSequence {

  /** Construct the sequence. */
  public A256255() {
    super(0, n -> Z.valueOf(n + 1 - Long.highestOneBit(n + 1)).multiply(6).add(1));
  }
}
