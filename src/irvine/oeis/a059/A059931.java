package irvine.oeis.a059;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A059931 Numbers n such that n and n^(1/2) combined use different digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A059931 extends FiniteSequence {

  /** Construct the sequence. */
  public A059931() {
    super(1, FINITE, new Z[0]);
    final A059930 seq = new A059930();
    for (Z k; (k = seq.next()) != null; ) {
      add(k.square());
    }
  }
}
