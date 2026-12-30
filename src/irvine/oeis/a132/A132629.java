package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132629 Number sigma(k)/digsum(k) for n such that sigma(k) is divisible by digsum(k).
 * @author Gregory Morse
 */
public class A132629 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132629() {
    super(1, new A132628(), k -> Functions.SIGMA1.z(k).divide(Functions.DIGIT_SUM.z(k)));
  }
}
