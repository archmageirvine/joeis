package irvine.oeis.a218;

import irvine.oeis.base.BinaryDescentSequence;

/**
 * A218543 Number of times when an odd number is encountered, when going from 2^(n+1)-1 to (2^n)-1 using the iterative process described in A071542.
 * @author Gregory Morse
 */
public class A218543 extends BinaryDescentSequence {

  /** Construct the sequence. */
  public A218543() {
    super(0, false, Count.ODD);
  }
}
