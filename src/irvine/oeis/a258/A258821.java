package irvine.oeis.a258;

import irvine.oeis.InverseSequence;

/**
 * A258821 Least number k such that A258772(k) = n.
 * @author Georg Fischer
 */
public class A258821 extends InverseSequence {

  /** Construct the sequence. */
  public A258821() {
    super(0, 0, new A258772());
  }
}
