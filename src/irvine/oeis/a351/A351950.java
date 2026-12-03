package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.oeis.a276.A276076;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351950 Arithmetic derivative of the factorial base exp-function: a(n) = A003415(A276076(n)).
 * @author Gregory Morse
 */
public class A351950 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351950() {
    super(0, new A276076(), Functions.ARD::z);
  }
}
