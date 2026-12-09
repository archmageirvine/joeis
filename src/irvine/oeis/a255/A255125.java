package irvine.oeis.a255;

import irvine.oeis.base.BinaryDescentSequence;

/**
 * A255125 Number of times a multiple of four is encountered when iterating from 2^(n+1)-2 to (2^n)-2 with the map x -&gt; x - (number of runs in binary representation of x).
 * @author Gregory Morse
 */
public class A255125 extends BinaryDescentSequence {

  /** Construct the sequence. */
  public A255125() {
    super(0, true, Count.MULTIPLES_OF_FOUR);
  }
}
