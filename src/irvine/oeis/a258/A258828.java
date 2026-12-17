package irvine.oeis.a258;

import irvine.oeis.InverseSequence;

/**
 * A258828 Least number k such that A258825(k) = n.
 * @author Georg Fischer
 */
public class A258828 extends InverseSequence {

  /** Construct the sequence. */
  public A258828() {
    super(0, 0, new A258825());
  }
}
