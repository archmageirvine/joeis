package irvine.oeis.a380;

/**
 * A380064 G.f. A(x) satisfies 1 + 5*A(x) = Sum_{n&gt;=0} (x + 4*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A380064 extends A380061 {

  /** Construct the sequence. */
  public A380064() {
    super(4);
  }
}
