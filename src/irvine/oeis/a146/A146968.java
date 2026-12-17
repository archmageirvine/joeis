package irvine.oeis.a146;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000142;

/**
 * A146968 Brocard's problem: positive integers k such that k!+1 is a square.
 * @author Georg Fischer
 */
public class A146968 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A146968() {
    super(1, 0, new A000142(), f -> f.add(1).isSquare());
  }
}
