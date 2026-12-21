package irvine.oeis.a304;

/**
 * A304192 G.f. A(x) satisfies: [x^n] (1+x)^(n*(n+1)) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304192 extends A304184 {

  /** Construct the sequence. */
  public A304192() {
    super(n -> n.multiply(n.add(1)));
  }
}
