package irvine.oeis.a099;

import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007416;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A099388 Number of partitions of the n-th minimal number into distinct minimal numbers.
 * @author Gregory Morse
 */
public class A099388 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A099388() {
    super(1, new A007416(), DirectSequence.create(new A099384())::a);
  }
}
