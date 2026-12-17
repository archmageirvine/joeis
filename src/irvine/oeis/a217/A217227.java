package irvine.oeis.a217;

import irvine.oeis.array.SwapFreeOccupancies;

/**
 * A217227 T(n,k)=Number of nXk arrays of occupancy after each element moves to some horizontal or vertical neighbor, with no 2-loops and with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A217227 extends SwapFreeOccupancies {

  /** Construct the sequence. */
  public A217227() {
    super(true, false, false, 2);
  }
}
