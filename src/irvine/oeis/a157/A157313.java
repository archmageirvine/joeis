package irvine.oeis.a157;

/**
 * A157313 G.f.: exp( Sum_{n&gt;=1} a(n)*x^n/n ) = Product_{n&gt;=1} 1/(1 - a(n-1)*x^n).
 * @author Gregory Morse
 */
public class A157313 extends A157311 {

  /** Construct the sequence. */
  public A157313() {
    super(false);
  }
}
