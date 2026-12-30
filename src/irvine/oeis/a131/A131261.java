package irvine.oeis.a131;

import irvine.oeis.a134.A134204;

/**
 * A131261 a(0)=3; for n&gt;0, a(n) = smallest odd prime not occurring earlier in the sequence such that a(n-1)+a(n) is a multiple of n.
 * @author Gregory Morse
 */
public class A131261 extends A134204 {

  /** Construct the sequence. */
  public A131261() {
    super(3);
  }
}
