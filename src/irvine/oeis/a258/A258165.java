package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a220.A220570;

/**
 * A258165 Odd non-Brazilian numbers &gt; 1.
 * @author Gregory Morse
 */
public class A258165 extends FilterSequence {

  /** Construct the sequence. */
  public A258165() {
    super(1, new A220570().skip(1), Z::isOdd);
  }
}
