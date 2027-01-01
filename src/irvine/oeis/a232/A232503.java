package irvine.oeis.a232;

import irvine.oeis.CollatzStatistic;

/**
 * A232503 Largest power of 2 in the Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A232503 extends CollatzStatistic {

  /** Construct the sequence. */
  public A232503() {
    super(orbit -> orbit.stream().filter(k -> k.bitCount() == 1).findFirst().orElseThrow());
  }
}
