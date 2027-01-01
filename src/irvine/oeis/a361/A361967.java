package irvine.oeis.a361;

import irvine.math.z.InverseUnitary;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A361967 Number of numbers k such that uphi(k) = n, where uphi is the unitary totient function (A047994).
 * @author Gregory Morse
 */
public class A361967 extends LambdaSequence {

  /** Construct the sequence. */
  public A361967() {
    super(1, n -> Z.valueOf(InverseUnitary.phi(Z.valueOf(n)).size()));
  }
}
