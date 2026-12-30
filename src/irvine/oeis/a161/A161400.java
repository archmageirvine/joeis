package irvine.oeis.a161;

import irvine.oeis.a006.A006995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161400 Positive integers that are palindromes (of even length) in binary, each made by concatenating two identical binary palindromes.
 * @author Gregory Morse
 */
public class A161400 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161400() {
    super(1, new A006995().skip(1), t -> t.shiftLeft(t.bitLength()).add(t));
  }
}
