package irvine.oeis.a240;

import irvine.oeis.recur.CallaghanSequence;

/**
 * A240835 a(n)=1 for n &lt;= s+k; thereafter a(n) = Sum_{i=0..k-1} a(n-i-s-a(n-i-1)) where s=0, k=4.
 * @author Gregory Morse
 */
public class A240835 extends CallaghanSequence {

  /** Construct the sequence. */
  public A240835() {
    super(4);
  }
}
