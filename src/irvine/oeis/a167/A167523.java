package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A167523 Positions of zero digits in A167503 (when all terms are concatenated).
 * @author Gregory Morse
 */
public class A167523 extends ComplementSequence {

  /** Construct the sequence. */
  public A167523() {
    super(1, Z.ONE, new SimpleTransformSequence(1, new A167503(), k -> new Z(k.toString(), 3)));
  }
}
