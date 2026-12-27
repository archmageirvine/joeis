package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a037.A037201;

/**
 * A376343 Positions of twos in the run-compressed (A037201) first differences (A001223) of the primes (A000040).
 * @author Gregory Morse
 */
public class A376343 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376343() {
    super(1, 1, new A037201(), 2L);
  }
}
