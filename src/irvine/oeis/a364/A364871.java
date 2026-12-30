package irvine.oeis.a364;

import irvine.oeis.Combiner;
import irvine.oeis.a365.A365017;
import irvine.oeis.a365.A365018;

/**
 * A364871 a(n) = B(n) - A(n), where A(1) = 0, B(1) = 1, and sequences A and B are the lexicographically earliest sequences that start with their respective first terms and contain no term whose binary expansion is the concatenation of any two earlier terms in that sequence.
 * @author Gregory Morse
 */
public class A364871 extends Combiner {

  /** Construct the sequence. */
  public A364871() {
    super(1, new A365018(), new A365017(), SUBTRACT);
  }
}
