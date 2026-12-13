package irvine.oeis.a386;

import irvine.oeis.FilterSequence;
import irvine.oeis.a228.A228058;
import irvine.oeis.a347.A347874;

/**
 * A386429 Odd composites k such that A342926(k) is even and A342926(2*k) is a multiple of 3 and which satisfy Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A386429 extends FilterSequence {

  /** Construct the sequence. */
  public A386429() {
    super(1, new A228058(), A347874::matches);
  }
}
