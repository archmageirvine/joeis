package irvine.oeis.a380;

/**
 * A380063 G.f. A(x) satisfies 1 + 4*A(x) = Sum_{n&gt;=0} (x + 3*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A380063 extends A380061 {

  /** Construct the sequence. */
  public A380063() {
    super(3);
  }
}
