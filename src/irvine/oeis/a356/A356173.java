package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.a296.A296210;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356173 a(n) = 1 if n is not divisible by two consecutive prime numbers, otherwise 0.
 * @author Gregory Morse
 */
public class A356173 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356173() {
    super(1, new A296210(), v -> Z.ONE.subtract(v));
  }
}
