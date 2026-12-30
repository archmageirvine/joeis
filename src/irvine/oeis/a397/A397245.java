package irvine.oeis.a397;

/**
 * A397245 O.g.f. satisfies A(x) = exp( x + Sum_{n&gt;=2} (4*n^2-1) * a(n)*x^n / (4*n^2) ).
 * @author Gregory Morse
 */
public class A397245 extends A397242 {

  /** Construct the sequence. */
  public A397245() {
    super(4);
  }
}
