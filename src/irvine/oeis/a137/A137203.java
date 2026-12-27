package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a108.A108852;

/**
 * A137203 Number of Fibonacci numbers less than or equal to n^2.
 * @author Gregory Morse
 */
public class A137203 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A137203() {
    super(0, new A108852(), 0, n -> Z.valueOf(n).square());
  }
}
