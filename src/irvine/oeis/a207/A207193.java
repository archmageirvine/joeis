package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A207193 Auxiliary function for computing the Carmichael lambda function (A002322).
 * @author Gregory Morse
 */
public class A207193 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A207193() {
    super(new A000961(), Functions.CARMICHAEL_LAMBDA::z);
  }
}
