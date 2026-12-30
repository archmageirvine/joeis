package irvine.oeis.a370;

/**
 * A370143 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} Product_{k=1..n} (x^k + 3*A(x)) = 1 + 4*Sum_{n&gt;=1} x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370143 extends A370141 {

  /** Construct the sequence. */
  public A370143() {
    super(3, 1);
  }
}
