package irvine.oeis.a393;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003415;
import irvine.oeis.a276.A276084;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A393041 Number of trailing zeros in the primorial base representation of the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A393041 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A393041() {
    super(2, DirectSequence.create(new A276084()), new A003415());
  }
}
