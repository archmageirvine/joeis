package irvine.oeis.a205;



/**
 * A205504 G.f.: exp( Sum_{n&gt;=1} x^n/n * exp( Sum_{k&gt;=1} binomial(2*n*k,n*k)/2 * x^(n*k)/k ) ).
 * @author Gregory Morse
 */
public class A205504 extends A205503 {

  /** Construct the sequence. */
  public A205504() {
    super(2);
  }
}
