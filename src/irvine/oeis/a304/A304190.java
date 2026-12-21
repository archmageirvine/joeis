package irvine.oeis.a304;

/**
 * A304190 G.f. A(x) satisfies: [x^n] (1+x)^((n-1)^2) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304190 extends A304184 {

  /** Construct the sequence. */
  public A304190() {
    super(n -> n.subtract(1).square());
  }
}
