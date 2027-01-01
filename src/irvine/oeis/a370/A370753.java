package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A370753 Antidiagonal products of A319840.
 * @author Gregory Morse
 */
public class A370753 extends LambdaSequence {

  /** Construct the sequence. */
  public A370753() {
    super(0, n -> n < 2 ? Z.ONE : Z.valueOf(2 * (n - 1)).pow(n - 2).multiply(n).multiply(n));
  }
}
