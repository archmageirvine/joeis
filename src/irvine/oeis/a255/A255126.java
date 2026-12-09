package irvine.oeis.a255;

import irvine.oeis.base.BinaryDescentSequence;

/**
 * A255126 Number of times a number of the form 4n+2 is encountered when iterating from 2^(n+1)-2 to (2^n)-2 with the map x -&gt; x - (number of runs in binary representation of x).
 * @author Gregory Morse
 */
public class A255126 extends BinaryDescentSequence {

  /** Construct the sequence. */
  public A255126() {
    super(0, true, Count.TWO_MOD_FOUR);
  }
}
