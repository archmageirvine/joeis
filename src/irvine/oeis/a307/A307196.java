package irvine.oeis.a307;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a275.A275609;

/**
 * A307196 Fill the plane with the square spiral with cells numbered as in A275609; sequence gives the cells along the North-West spoke starting at the origin.
 * the North-West spoke starting at the origin.
 * @author Gregory Morse
 */
public class A307196 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A307196() {
    super(0, new A275609(), -1, 1, true);
  }
}
