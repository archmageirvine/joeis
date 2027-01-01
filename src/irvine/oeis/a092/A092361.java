package irvine.oeis.a092;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A092361 Palindromic numbers containing one or more odd digits.
 * @author Gregory Morse
 */
public class A092361 extends FilterSequence {

  /** Construct the sequence. */
  public A092361() {
    super(1, new A002113(), n -> n.toString().matches(".*[13579].*"));
  }
}
