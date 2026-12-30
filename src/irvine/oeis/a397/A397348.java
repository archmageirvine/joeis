package irvine.oeis.a397;

/**
 * A397348 O.g.f. satisfies A(x) = exp( x + Sum_{n&gt;=2} (3*n^2 - 1) * a(n)*x^n / (3*n^2) ).
 * @author Gregory Morse
 */
public class A397348 extends A397242 {

  /** Construct the sequence. */
  public A397348() {
    super(3);
  }
}
