package irvine.oeis.a277;

import irvine.oeis.MarkedPartMultiplicity;

/**
 * A277100 Irregular triangle read by rows: T(n,k) is the number of partitions of n having k distinct parts i (i&gt;=2) of multiplicity i-1 (n&gt;=0).
 * @author Gregory Morse
 */
public class A277100 extends MarkedPartMultiplicity {

  /** Construct the sequence. */
  public A277100() {
    super(-1, Mode.ROWS);
  }
}
