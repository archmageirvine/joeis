package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379118 Characteristic function of A379114, numbers k that have a proper unitary divisor d &gt; 1 such that A048720(A065621(sigma(d)),sigma(k/d)) is equal to sigma(k).
 * @author Gregory Morse
 */
public class A379118 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379118() {
    super(1, new A379113(), v -> v.isOne() ? Z.ZERO : Z.ONE);
  }
}
