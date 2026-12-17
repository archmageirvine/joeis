package irvine.oeis.a258;

import irvine.oeis.InverseSequence;

/**
 * A258824 Least number k such that A258822(k) = n.
 * @author Georg Fischer
 */
public class A258824 extends InverseSequence {

  /** Construct the sequence. */
  public A258824() {
    super(0, 0, new A258822());
  }
}
