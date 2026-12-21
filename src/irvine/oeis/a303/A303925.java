package irvine.oeis.a303;

/**
 * A303925 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( 1 + x*A(x)^(n+2) - A(x) )^n.
 * @author Gregory Morse
 */
public class A303925 extends A303923 {

  /** Construct the sequence. */
  public A303925() {
    super(3, false);
  }
}
