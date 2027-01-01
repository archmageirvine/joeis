package irvine.oeis.a345;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A345350 Even triangular numbers such that the next integer is nonprime.
 * @author Gregory Morse
 */
public class A345350 extends FilterSequence {

  /** Construct the sequence. */
  public A345350() {
    super(1, new A000217(), n -> n.isEven() && !n.add(1).isProbablePrime());
  }
}
