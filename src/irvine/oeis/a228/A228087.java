package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A228087 a(n) = largest k which satisfies n = k + bitcount(k), or 0 if no such k exists. Here bitcount(k) (A000120) gives the number of 1's in binary representation of nonnegative integer k.
 * @author Gregory Morse
 */
public class A228087 extends LambdaSequence {

  /** Construct the sequence. */
  public A228087() {
    super(0, n -> Z.valueOf(A228086.preimage(n, false)));
  }
}
