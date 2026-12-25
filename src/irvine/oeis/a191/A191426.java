package irvine.oeis.a191;

import irvine.oeis.triangle.IteratedDispersion;

/**
 * A191426 Dispersion of (3+[n*r]), where r=(golden ratio)=(1+sqrt(5))/2 and [ ]=floor, by antidiagonals.
 * @author Gregory Morse
 */
public class A191426 extends IteratedDispersion {

  /** Construct the sequence. */
  public A191426() {
    super(n -> n.add(n.square().multiply(5).sqrt()).divide2().add(3), false);
  }
}
