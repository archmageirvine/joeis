package irvine.oeis.a337;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a230.A230103;

/**
 * A337718 Numbers that can be written as (m + product of digits of m) for some m.
 * @author Gregory Morse
 */
public class A337718 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A337718() {
    super(1, 0, new A230103(), NONZERO);
  }
}
