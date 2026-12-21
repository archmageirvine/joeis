package irvine.oeis.a303;

/**
 * A303924 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( 1 + x*A(x)^(n+1) - A(x) )^n.
 * @author Gregory Morse
 */
public class A303924 extends A303923 {

  /** Construct the sequence. */
  public A303924() {
    super(2, false);
  }
}
