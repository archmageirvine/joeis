package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;

/**
 * A235223 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with 2X2 edge jumps all no more than +1 in one of the clockwise or counterclockwise directions or both.
 * @author Gregory Morse
 */
public class A235223 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A235223() {
    super(1, 2, 2, 3, Rule.BOUNDED_RISE_DIRECTIONS, false, true, 1, 2);
  }
}
