package irvine.oeis.a307;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a296.A296338;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A307608 Number of partitions of n^2 into consecutive positive squares.
 * @author Gregory Morse
 */
public class A307608 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A307608() {
    super(1, new A000290().skip(1), DirectSequence.create(new A296338())::a);
  }
}
