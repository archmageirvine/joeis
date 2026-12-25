package irvine.oeis.a346;

import irvine.oeis.a330.A330348;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346392 a(n) is the number of proper divisors of n ending with the same digit as n.
 * @author Gregory Morse
 */
public class A346392 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A346392() {
    super(1, new A330348(), k -> k.subtract(1));
  }
}
