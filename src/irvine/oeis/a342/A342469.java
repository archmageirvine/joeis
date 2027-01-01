package irvine.oeis.a342;

import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a000.A000290;
import irvine.oeis.a000.A000326;

/**
 * A342469 Positive numbers that are triangular, square or pentagonal.
 * @author Gregory Morse
 */
public class A342469 extends UnionSequence {

  /** Construct the sequence. */
  public A342469() {
    super(1, new A000217().skip(1), new A000290().skip(1), new A000326().skip(1));
  }
}
