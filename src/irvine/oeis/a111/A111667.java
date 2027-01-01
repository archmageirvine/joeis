package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111667 Abundance of admirable numbers.
 * @author Gregory Morse
 */
public class A111667 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A111667() {
    super(1, new A111592(), n -> Functions.SIGMA1.z(n).subtract(n.multiply2()));
  }
}
