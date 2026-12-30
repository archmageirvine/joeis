package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A253608 The binary representation of a(n) is the concatenation of n and the binary complement of n, A035327(n).
 * @author Gregory Morse
 */
public class A253608 extends LambdaSequence {

  /** Construct the sequence. */
  public A253608() {
    super(1, n -> Z.valueOf(n + 1).shiftLeft(Long.SIZE - Long.numberOfLeadingZeros(n)).subtract(n + 1));
  }
}
