package irvine.oeis.a397;

/**
 * A397345 O.g.f. satisfies A(x) = exp( x + Sum_{n&gt;=2} (5*n^2 - 1) * a(n)*x^n / (5*n^2) ).
 * @author Gregory Morse
 */
public class A397345 extends A397242 {

  /** Construct the sequence. */
  public A397345() {
    super(5);
  }
}
