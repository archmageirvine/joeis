package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a056.A056524;

/**
 * A132285 Odd palindromes with an even number of digits.
 * @author Gregory Morse
 */
public class A132285 extends FilterSequence {

  /** Construct the sequence. */
  public A132285() {
    super(1, new A056524(), n -> n.isOdd());
  }
}
