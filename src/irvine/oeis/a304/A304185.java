package irvine.oeis.a304;

/**
 * A304185 G.f. A(x) satisfies: 0 = [x^n] (1+x)^(n*(n+1)/2) / A(x) for n&gt;0.
 * @author Gregory Morse
 */
public class A304185 extends A304184 {

  /** Construct the sequence. */
  public A304185() {
    super(n -> n.multiply(n.add(1)).divide2());
  }
}
