package irvine.oeis.a291;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A291042 One powerful arithmetic progression with nontrivial difference and maximal length.
 * @author Georg Fischer, Gregory Morse
 */
public class A291042 extends FiniteSequence {

  /** Construct the sequence. */
  public A291042() {
    super(1, FINITE, new Z[0]);
    final Z scale = Z.THREE.pow(24).multiply(Z.FIVE.pow(30)).multiply(Z.valueOf(11).pow(24)).multiply(Z.valueOf(17).pow(20));
    for (int k = 1; k <= 33; k += 8) {
      add(scale.multiply(k));
    }
  }
}
