package irvine.oeis.a259;

import irvine.oeis.a002.A002522;
import irvine.oeis.a033.A033676;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A259036 Smallest divisor of n^2+1 &gt;= sqrt(n^2+1).
 * @author Gregory Morse
 */
public class A259036 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A259036() {
    this(new A033676());
  }

  private A259036(final A033676 lower) {
    super(new A002522(), n -> n.divide(lower.a(n)));
  }
}
