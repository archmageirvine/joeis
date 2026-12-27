package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304536 Binary weight of terms of A304533; Number of terms of A050376 in "Fermi-Dirac factorization" of A304531(1+n).
 * @author Gregory Morse
 */
public class A304536 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304536() {
    super(0, new A304533(), k -> Z.valueOf(k.bitCount()));
  }
}
