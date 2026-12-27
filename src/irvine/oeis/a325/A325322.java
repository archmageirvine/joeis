package irvine.oeis.a325;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;
import irvine.oeis.a125.A125134;

/**
 * A325322 Palindromes in base 10 that are Brazilian.
 * @author Gregory Morse
 */
public class A325322 extends FilterSequence {

  /** Construct the sequence. */
  public A325322() {
    super(1, new A002113().skip(1), n -> A125134.representations(n.longValueExact()) > 0);
  }
}
