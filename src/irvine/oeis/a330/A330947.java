package irvine.oeis.a330;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006450;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A330947 Nonprime numbers whose prime indices are all prime numbers.
 * @author Gregory Morse
 */
public class A330947 extends FilterSequence {

  /** Construct the sequence. */
  public A330947() {
    super(1, new MultiplicativeClosureSequence(1, new A006450()), NONPRIME);
  }
}
