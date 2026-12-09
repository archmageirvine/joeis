package irvine.oeis.a255;

import irvine.oeis.base.BinaryDescentSequence;

/**
 * A255063 Number of times an evil number is encountered when iterating from 2^(n+1)-2 to (2^n)-2 with the map x -&gt; x - (number of runs in binary representation of x).
 * @author Gregory Morse
 */
public class A255063 extends BinaryDescentSequence {

  /** Construct the sequence. */
  public A255063() {
    super(0, true, Count.EVIL);
  }
}
