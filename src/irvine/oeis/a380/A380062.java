package irvine.oeis.a380;

/**
 * A380062 G.f. A(x) satisfies 1 + 3*A(x) = Sum_{n&gt;=0} (x + 2*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A380062 extends A380061 {

  /** Construct the sequence. */
  public A380062() {
    super(2);
  }
}
