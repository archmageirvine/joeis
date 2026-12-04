package irvine.oeis.a358;

import irvine.oeis.FilterPositionSequence;

/**
 * A358673 Numbers k such that for all factorizations of k as x*y, the sum (x * y') + (x' * y) is carryfree when the addition is done in the primorial base, A049345. Here n' stands for A003415(n), the arithmetic derivative of n.
 * addition is done in the primorial base, A049345. Here n' stands for A003415(n), the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A358673 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A358673() {
    super(1, 1, new A358672(), 1);
  }
}
