package irvine.oeis.a358;

import irvine.oeis.FilterPositionSequence;

/**
 * A358674 Numbers k for which there is a factorization of k into such a pair of natural numbers x and y, that the sum (x * y') + (x' * y) will generate at least one carry when the addition is done in the primorial base. Here n' stands for A003415(n), the arithmetic derivative of n.
 * sum (x * y') + (x' * y) will generate at least one carry when the addition is done in the primorial base. Here n'
 * stands for A003415(n), the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A358674 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A358674() {
    super(1, 1, new A358672(), 0);
  }
}
