package irvine.oeis.a304;

/**
 * A304644 G.f. A(x) satisfies: [x^n] (1+x)^(n^4) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304644 extends A304184 {

  /** Construct the sequence. */
  public A304644() {
    super(n -> n.pow(4));
  }
}
