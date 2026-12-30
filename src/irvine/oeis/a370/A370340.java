package irvine.oeis.a370;

/**
 * A370340 Expansion of g.f. A(x) satisfying Sum_{n&gt;=0} Product_{k=1..n} (x^(2*k-1) - 3*A(x)) = 1 - 2*Sum_{n&gt;=1} x^(n^2).
 * @author Gregory Morse
 */
public class A370340 extends A370141 {

  /** Construct the sequence. */
  public A370340() {
    super(-3, 2);
  }
}
