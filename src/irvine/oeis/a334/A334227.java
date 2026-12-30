package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334227 Length of the shortest prefix of the Thue-Morse sequence (A010060) containing, as subwords, all length-n blocks appearing in A010060.
 * @author Gregory Morse
 */
public class A334227 extends LambdaSequence {

  /** Construct the sequence. */
  public A334227() {
    super(0, n -> Z.valueOf(Long.highestOneBit(n - 2)).multiply(6).add(n - 1), 0, 2, 7);
  }
}
