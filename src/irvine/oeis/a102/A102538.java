package irvine.oeis.a102;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000037;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A102538 Numbers m not of the form k*(k+2) that have a single '1' in the periodic part of the continued fraction of sqrt(n).
 * @author Gregory Morse
 */
public class A102538 extends FilterSequence {

  /** Construct the sequence. */
  public A102538() {
    super(1, new A000037(), v -> !v.add(1).isSquare() && SquareRootPeriod.terms(v.longValueExact()).filter(k -> k == 1).limit(2).count() == 1);
  }
}
