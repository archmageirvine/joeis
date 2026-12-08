package irvine.oeis.a307;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a275.A275609;

/**
 * A307193 Fill the plane with the square spiral with cells numbered as in A275609; sequence gives the cells along the East spoke starting at the origin.
 * the East spoke starting at the origin.
 * @author Gregory Morse
 */
public class A307193 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A307193() {
    super(0, new A275609(), 1, 0, true);
  }
}
