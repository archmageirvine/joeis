package irvine.oeis.a380;

import irvine.oeis.FilterPositionSequence;

/**
 * A380525 Squarefree numbers k such that for all factorizations of k as x*y, the sum (x * y') + (x' * y) is carryless when the addition is done in the primorial base, A049345. Here n' stands for A003415(n), the arithmetic derivative of n.
 * carryless when the addition is done in the primorial base, A049345. Here n' stands for A003415(n), the arithmetic
 * derivative of n.
 * @author Gregory Morse
 */
public class A380525 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380525() {
    super(1, 1, new A380524(), 1);
  }
}
