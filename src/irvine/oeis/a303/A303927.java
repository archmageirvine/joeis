package irvine.oeis.a303;

/**
 * A303927 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1 + x*A(x)^2)^n - A(x) )^n.
 * @author Gregory Morse
 */
public class A303927 extends A303923 {

  /** Construct the sequence. */
  public A303927() {
    super(2, true);
  }
}
