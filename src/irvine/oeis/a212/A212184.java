package irvine.oeis.a212;

import irvine.oeis.base.HighlyCompositeFactorizationArray;

/**
 * A212184 Row n of table gives exponents &gt;= 2 in canonical prime factorization of n-th highly composite number (A002182(n)), in nonincreasing order, or 0 if no such exponent exists.
 * @author Gregory Morse
 */
public class A212184 extends HighlyCompositeFactorizationArray {

  /** Construct the sequence. */
  public A212184() {
    super(Mode.REPEATED_EXPONENTS);
  }
}
