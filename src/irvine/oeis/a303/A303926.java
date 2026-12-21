package irvine.oeis.a303;

/**
 * A303926 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1 + x*A(x))^n - A(x) )^n.
 * @author Gregory Morse
 */
public class A303926 extends A303923 {

  /** Construct the sequence. */
  public A303926() {
    super(1, true);
  }
}
