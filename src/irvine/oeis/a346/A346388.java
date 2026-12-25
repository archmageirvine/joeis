package irvine.oeis.a346;

import irvine.oeis.DirectSequence;
import irvine.oeis.a053.A053742;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346388 a(n) is the number of proper divisors of A053742(n) ending with 5.
 * @author Gregory Morse
 */
public class A346388 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346388() {
    super(0, new A053742(), DirectSequence.create(new A346392())::a);
  }
}
