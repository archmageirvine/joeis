package irvine.oeis.a240;

import irvine.oeis.recur.CallaghanSequence;

/**
 * A240829 a(1)=-1, a(2)=0, a(3)=1; thereafter a(n) = Sum(a(n-i-s-a(n-i-1)),i=0..k-1) where s=0, k=3.
 * @author Gregory Morse
 */
public class A240829 extends CallaghanSequence {

  /** Construct the sequence. */
  public A240829() {
    super(3, true);
  }
}
