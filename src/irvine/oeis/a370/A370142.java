package irvine.oeis.a370;

/**
 * A370142 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} Product_{k=1..n} (x^k + 2*A(x)) = 1 + 3*Sum_{n&gt;=1} x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370142 extends A370141 {

  /** Construct the sequence. */
  public A370142() {
    super(2, 1);
  }
}
