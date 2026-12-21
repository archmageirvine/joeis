package irvine.oeis.a304;

/**
 * A304188 G.f. A(x) satisfies: [x^n] (1+x)^((n+1)*(n+2)) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304188 extends A304184 {

  /** Construct the sequence. */
  public A304188() {
    super(n -> n.add(1).multiply(n.add(2)));
  }
}
