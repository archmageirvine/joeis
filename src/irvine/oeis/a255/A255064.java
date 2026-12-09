package irvine.oeis.a255;

import irvine.oeis.base.BinaryDescentSequence;

/**
 * A255064 Number of times an odious number is encountered when iterating from 2^(n+1)-2 to (2^n)-2 with the map x -&gt; x - (number of runs in binary representation of x).
 * @author Gregory Morse
 */
public class A255064 extends BinaryDescentSequence {

  /** Construct the sequence. */
  public A255064() {
    super(0, true, Count.ODIOUS);
  }
}
