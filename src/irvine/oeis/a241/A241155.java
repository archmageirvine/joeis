package irvine.oeis.a241;

import irvine.oeis.recur.CallaghanSequence;

/**
 * A241155 a(n)=1 for n &lt;= s+k; thereafter a(n) = Sum_{i=0..k-1} a(n-i-s-a(n-i-1)) where s=0, k=6.
 * @author Gregory Morse
 */
public class A241155 extends CallaghanSequence {

  /** Construct the sequence. */
  public A241155() {
    super(6);
  }
}
