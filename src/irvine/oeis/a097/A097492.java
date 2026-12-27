package irvine.oeis.a097;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a006.A006512;

/**
 * A097492 a(n) = product of first n terms of A006512.
 * @author Gregory Morse
 */
public class A097492 extends PartialProductSequence {

  /** Construct the sequence. */
  public A097492() {
    super(1, new A006512());
  }
}
