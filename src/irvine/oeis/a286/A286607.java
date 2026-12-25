package irvine.oeis.a286;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A286607 Numbers that are not divisible by the sum of their factorial base digits (A034968).
 * @author Gregory Morse
 */
public class A286607 extends FilterSequence {

  /** Construct the sequence. */
  public A286607() {
    super(1, new A000027(), n -> n.mod(FactorialDigitArithmetic.sum(n)) != 0);
  }
}
