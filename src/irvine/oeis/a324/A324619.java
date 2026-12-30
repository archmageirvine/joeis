package irvine.oeis.a324;

/**
 * A324619 G.f. A(x) = Sum_{n&gt;=0} x^n*(A(x)^n + i)^n/(1 + i*x*A(x)^n)^(n+1), where i^2 = -1.
 * @author Gregory Morse
 */
public class A324619 extends A324616 {

  /** Construct the sequence. */
  public A324619() {
    super(-1, false);
  }
}
