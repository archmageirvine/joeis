package irvine.oeis.a324;

/**
 * A324618 G.f. A(x) = Sum_{n&gt;=0} x^n*(A(x)^n - 1)^n/(1 - x*A(x)^n)^(n+1).
 * @author Gregory Morse
 */
public class A324618 extends A324616 {

  /** Construct the sequence. */
  public A324618() {
    super(1, false);
  }
}
