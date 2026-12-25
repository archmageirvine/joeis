package irvine.oeis.a191;

import irvine.oeis.triangle.IteratedDispersion;

/**
 * A191429 Dispersion of ([n*sqrt(2)+2]), where [ ]=floor, by antidiagonals.
 * @author Gregory Morse
 */
public class A191429 extends IteratedDispersion {

  /** Construct the sequence. */
  public A191429() {
    super(n -> n.square().multiply2().sqrt().add(2), false);
  }
}
