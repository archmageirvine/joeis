package irvine.oeis.a307;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a275.A275609;

/**
 * A307197 Fill the plane with the square spiral with cells numbered as in A275609; sequence gives the cells along the West spoke starting at the origin.
 * the West spoke starting at the origin.
 * @author Gregory Morse
 */
public class A307197 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A307197() {
    super(0, new A275609(), -1, 0, true);
  }
}
