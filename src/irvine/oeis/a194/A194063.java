package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a006.A006578;

/**
 * A194063 Natural fractal sequence of A006578.
 * @author Gregory Morse
 */
public class A194063 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194063() {
    super(1, new A006578().skip(1), Mode.FRACTAL);
  }
}
