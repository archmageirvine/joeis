package irvine.oeis.a307;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a275.A275609;

/**
 * A307194 Fill the plane with the square spiral with cells numbered as in A275609; sequence gives the cells along the North-East spoke starting at the origin.
 * the North-East spoke starting at the origin.
 * @author Gregory Morse
 */
public class A307194 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A307194() {
    super(0, new A275609(), 1, 1, true);
  }
}
