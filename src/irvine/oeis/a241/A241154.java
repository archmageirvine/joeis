package irvine.oeis.a241;

import irvine.oeis.recur.CallaghanSequence;

/**
 * A241154 a(n)=1 for n &lt;= s+k; thereafter a(n) = Sum(a(n-i-s-a(n-i-1)),i=0..k-1) where s=0, k=5.
 * @author Gregory Morse
 */
public class A241154 extends CallaghanSequence {

  /** Construct the sequence. */
  public A241154() {
    super(5);
  }
}
