package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372358 a(n) = n XOR A086893(1+A000523(n)), where XOR is a bitwise-XOR, A003987.
 * @author Gregory Morse
 */
public class A372358 extends LambdaSequence {

  /** Construct the sequence. */
  public A372358() {
    super(1, k -> Z.valueOf(k).xor(CollatzBinaryExpansion.stern(Z.valueOf(k).bitLength())));
  }
}
