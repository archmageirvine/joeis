package irvine.oeis.a304;

/**
 * A304398 G.f. A(x) satisfies: [x^n] (1+x)^((n+1)^3) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304398 extends A304184 {

  /** Construct the sequence. */
  public A304398() {
    super(n -> n.add(1).pow(3));
  }
}
