package irvine.oeis.a355;

/**
 * A355071 G.f.: Sum_{n&gt;=0} a(n)*x^n/(n!*4^(n*(n-1)/2)) = log( Sum_{n&gt;=0} x^n/(n!*4^(n*(n-1)/2)) ).
 * @author Gregory Morse
 */
public class A355071 extends A355070 {

  /** Construct the sequence. */
  public A355071() {
    super(4, true);
  }
}
