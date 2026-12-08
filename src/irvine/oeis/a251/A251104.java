package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.oeis.a098.A098548;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251104 Largest prime factor of A098548(n).
 * @author Gregory Morse
 */
public class A251104 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251104() {
    super(1, new A098548(), Functions.GPF::z);
  }
}
