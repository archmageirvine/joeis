package irvine.oeis.a206;

/**
 * A206302 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Product_{d|n} A(x^d)^(n/d).
 * @author Gregory Morse
 */
public class A206302 extends A206301 {

  /** Construct the sequence. */
  public A206302() {
    super((j, k) -> j % k == 0 ? j / k : 0);
  }
}
