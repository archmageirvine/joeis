package irvine.oeis.a304;

/**
 * A304189 G.f. A(x) satisfies: [x^n] (1+x)^(n*(n-1)) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304189 extends A304184 {

  /** Construct the sequence. */
  public A304189() {
    super(n -> n.multiply(n.subtract(1)));
  }
}
