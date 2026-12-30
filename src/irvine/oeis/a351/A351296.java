package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.oeis.a090.A090897;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351296 The sum of the next n digits of Pi.
 * @author Gregory Morse
 */
public class A351296 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351296() {
    super(1, new A090897(), t -> Functions.DIGIT_SUM.z(t));
  }
}
