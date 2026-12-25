package irvine.oeis.a355;

/**
 * A355074 G.f.: Sum_{n&gt;=0} a(n)*x^n/(n!*4^(n*(n-1)/2)) = exp( Sum_{n&gt;=1} x^n/(n!*4^(n*(n-1)/2)) ).
 * @author Gregory Morse
 */
public class A355074 extends A355070 {

  /** Construct the sequence. */
  public A355074() {
    super(4, false);
  }
}
