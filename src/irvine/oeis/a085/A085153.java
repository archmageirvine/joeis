package irvine.oeis.a085;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002473;

/**
 * A085153 All prime factors of n and n+1 are &lt;= 7. (Related to the abc conjecture.).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085153 extends FiniteSequence {

  /** Construct the sequence. */
  public A085153() {
    super(1, FINITE, A085152.consecutive(4, new A002473(), 2));
  }
}
