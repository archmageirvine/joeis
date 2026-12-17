package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;

/**
 * A234769 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with 2X2 edge jumps all no more than +1 in one of the clockwise or counterclockwise directions but not both.
 * @author Gregory Morse
 */
public class A234769 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234769() {
    super(1, 2, 2, 4, Rule.BOUNDED_RISE_DIRECTIONS, false, false, 1);
  }
}
