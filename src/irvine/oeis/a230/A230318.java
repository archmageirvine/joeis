package irvine.oeis.a230;

/**
 * A230318 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n/n! * Product_{k=1..n} A(k*x)^(1/k).
 * @author Gregory Morse
 */
public class A230318 extends A230317 {

  /** Construct the sequence. */
  public A230318() {
    super(true);
  }
}
