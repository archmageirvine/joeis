package irvine.oeis.a206;



/**
 * A206639 G.f. A(x) satisfies A(x) = Sum_{n&gt;=0} x^(n^2) * A(x)^(2*n) / Product_{k=1..n} (1 - x^k*A(x))^2.
 * @author Gregory Morse
 */
public class A206639 extends A206637 {

  /** Construct the sequence. */
  public A206639() {
    super(1);
  }
}
