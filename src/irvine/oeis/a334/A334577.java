package irvine.oeis.a334;

import irvine.oeis.a020.A020990;

/**
 * A334577 a(n) is the Y-coordinate of the n-th point of the space filling curve P defined in Comments section; sequence A334576 gives X-coordinates.
 * @author Gregory Morse
 */
public class A334577 extends A334576 {

  /** Construct the sequence. */
  public A334577() {
    super(new A020990());
  }
}
