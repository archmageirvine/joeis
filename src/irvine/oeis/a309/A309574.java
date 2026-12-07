package irvine.oeis.a309;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a055.A055947;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A309574 n-th prime minus its ternary (base 3) reversal.
 * @author Gregory Morse
 */
public class A309574 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A309574() {
    super(1, DirectSequence.create(new A055947()), new A000040());
  }
}
