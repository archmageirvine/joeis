package irvine.oeis.a357;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A357849 Number of integer partitions (w,x,y) summing to n such that 2w = 3x + 4y.
 * O.g.f.: x^8*(1+x^3)/((1-x^5)*(1-x^11)).
 * @author Gregory Morse
 */
public class A357849 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A357849() {
    super(0, new long[] {0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1}, new long[] {1, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 1});
  }
}
