package irvine.oeis.a402;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a033.A033949;

/**
 * A402453 Numbers k such that the minimal element of some coset of (Z/kZ)*^2 in (Z/kZ)* is composite, where (Z/kZ)* is the multiplicative group of integers modulo k and (Z/kZ)*^2 is the subgroup of squares.
 * @author Gregory Morse
 */
public class A402453 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A402453() {
    super(new A033949(), new A402452());
  }
}
