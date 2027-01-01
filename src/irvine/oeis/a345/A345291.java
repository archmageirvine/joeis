package irvine.oeis.a345;

import irvine.oeis.InverseSequence;

/**
 * A345291 a(n) is the least k &gt;= 0 such that A345290(k) = n.
 * @author Gregory Morse
 */
public class A345291 extends InverseSequence {

  /** Construct the sequence. */
  public A345291() {
    super(0, 0, new A345290());
  }
}
