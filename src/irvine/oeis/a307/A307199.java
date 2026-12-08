package irvine.oeis.a307;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a275.A275609;

/**
 * A307199 Fill the plane with the square spiral with cells numbered as in A275609; sequence gives the cells along the South spoke starting at the origin.
 * the South spoke starting at the origin.
 * @author Gregory Morse
 */
public class A307199 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A307199() {
    super(0, new A275609(), 0, -1, true);
  }
}
