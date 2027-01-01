package irvine.oeis.a384;

import irvine.oeis.MultiplicativeSequence;

/**
 * A384249 The number of integers k from 1 to n such that the greatest divisor of k that is an infinitary divisor of n is squarefree.
 * @author Gregory Morse
 */
public class A384249 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A384249() {
    super(1, (p, e) -> e == 1 ? p : p.pow(e).subtract(p.pow(e - Integer.lowestOneBit(e & ~1))));
  }
}
