package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.oeis.a023.A023200;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A167608 Digit sum of cousin prime pairs.
 * @author Gregory Morse
 */
public class A167608 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A167608() {
    super(1, new A023200(), p -> Functions.DIGIT_SUM.z(p).add(Functions.DIGIT_SUM.z(p.add(4))));
  }
}
