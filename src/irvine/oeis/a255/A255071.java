package irvine.oeis.a255;

import irvine.oeis.base.BinaryDescentSequence;

/**
 * A255071 Number of steps required to reach (2^n)-2 from 2^(n+1)-2 by iterating the map x -&gt; x - (number of runs in binary representation of x).
 * @author Gregory Morse
 */
public class A255071 extends BinaryDescentSequence {

  /** Construct the sequence. */
  public A255071() {
    super(1, true, Count.STEPS);
  }
}
