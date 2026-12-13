package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.oeis.a292.A292270;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293218 a(n) = A007913(A292270(n)).
 * @author Gregory Morse
 */
public class A293218 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A293218() {
    super(0, new A292270(), Functions.CORE::z);
  }
}
