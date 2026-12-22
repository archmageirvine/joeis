package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a182.A182175;

/**
 * A219110 Numbers for which at least one sum of two adjacent digits is not prime.
 * @author Gregory Morse
 */
public class A219110 extends ComplementSequence {

  /** Construct the sequence. */
  public A219110() {
    super(1, Z.ONE, new A182175());
  }
}
