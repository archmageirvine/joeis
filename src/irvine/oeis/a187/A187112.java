package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A187112 a(n) = cube root of the largest proper divisor of A187104(n).
 * @author Gregory Morse
 */
public class A187112 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A187112() {
    super(1, new A187104(), n -> n.divide(Functions.LPF.z(n)).root(3));
  }
}
