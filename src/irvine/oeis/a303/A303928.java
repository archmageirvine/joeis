package irvine.oeis.a303;

/**
 * A303928 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1 + x*A(x)^3)^n - A(x) )^n.
 * @author Gregory Morse
 */
public class A303928 extends A303923 {

  /** Construct the sequence. */
  public A303928() {
    super(3, true);
  }
}
