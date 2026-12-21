package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A372436 Numbers whose binary indices and prime indices have the same maximum.
 * @author Gregory Morse
 */
public class A372436 extends FilterSequence {

  /** Construct the sequence. */
  public A372436() {
    super(1, new A000027(), n -> !n.isOne() && Functions.PRIME_PI.z(Functions.GPF.z(n)).equals(Z.valueOf(n.bitLength())));
  }
}
