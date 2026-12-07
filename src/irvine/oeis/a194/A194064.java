package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a006.A006578;

/**
 * A194064 Natural interspersion of A006578; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194064 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194064() {
    super(1, new A006578().skip(1), Mode.ARRAY);
  }
}
