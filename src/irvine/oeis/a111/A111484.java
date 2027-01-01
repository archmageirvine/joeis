package irvine.oeis.a111;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A111484 Triangular numbers all of whose digits are nonprimes.
 * @author Gregory Morse
 */
public class A111484 extends FilterSequence {

  /** Construct the sequence. */
  public A111484() {
    super(1, new A000217(), n -> n.toString().chars().noneMatch(c -> c == '2' || c == '3' || c == '5' || c == '7'));
  }
}
