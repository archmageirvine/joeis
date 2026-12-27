package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a328.A328668;

/**
 * A329367 Numbers whose binary expansion, without the most significant digit, is not a necklace.
 * @author Gregory Morse
 */
public class A329367 extends ComplementSequence {

  /** Construct the sequence. */
  public A329367() {
    super(1, Z.ZERO, new A328668());
  }
}
