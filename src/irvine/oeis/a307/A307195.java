package irvine.oeis.a307;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a275.A275609;

/**
 * A307195 Fill the plane with the square spiral with cells numbered as in A275609; sequence gives the cells along the North spoke starting at the origin.
 * the North spoke starting at the origin.
 * @author Gregory Morse
 */
public class A307195 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A307195() {
    super(0, new A275609(), 0, 1, true);
  }
}
