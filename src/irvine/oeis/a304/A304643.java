package irvine.oeis.a304;

/**
 * A304643 G.f. A(x) satisfies: [x^n] (1+x)^(n^3) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304643 extends A304184 {

  /** Construct the sequence. */
  public A304643() {
    super(n -> n.pow(3));
  }
}
