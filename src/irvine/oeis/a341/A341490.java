package irvine.oeis.a341;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a088.A088177;

/**
 * A341490 Numbers k such that A088177(k) = 1.
 * @author Gregory Morse
 */
public class A341490 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A341490() {
    super(1, 1, new A088177(), 1L);
  }
}
