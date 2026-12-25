package irvine.oeis.a240;

import irvine.oeis.recur.CallaghanSequence;

/**
 * A240830 a(n)=1 for n &lt;= s+k; thereafter a(n) = Sum(a(n-i-s-a(n-i-1)),i=0..k-1) where s=0, k=7.
 * @author Gregory Morse
 */
public class A240830 extends CallaghanSequence {

  /** Construct the sequence. */
  public A240830() {
    super(7);
  }
}
