package irvine.oeis.a294;

import irvine.oeis.DifferenceSequence;

/**
 * A294961 a(n) is the number of E-toothpicks added at n-th stage in the structure of the snowflake cellular automaton of A294960.
 * automaton of A294960.
 * @author Gregory Morse
 */
public class A294961 extends DifferenceSequence {

  /** Construct the sequence. */
  public A294961() {
    super(1, new A294960());
  }
}
