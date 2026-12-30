package irvine.oeis.a370;

/**
 * A370144 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} Product_{k=1..n} (x^k + 4*A(x)) = 1 + 5*Sum_{n&gt;=1} x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370144 extends A370141 {

  /** Construct the sequence. */
  public A370144() {
    super(4, 1);
  }
}
