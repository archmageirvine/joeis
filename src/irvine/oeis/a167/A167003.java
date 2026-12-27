package irvine.oeis.a167;

/**
 * A167003 G.f. A(x) satisfies: Sum_{n&gt;=0} log(A(3^n*x))^n/n! = 1 + Sum_{n&gt;=0} 3^(3^n-n)*x^(3^n).
 * @author Gregory Morse
 */
public class A167003 extends A167000 {

  /** Construct the sequence. */
  public A167003() {
    super(3);
  }
}
