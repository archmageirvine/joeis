package irvine.oeis.a304;

/**
 * A304399 G.f. A(x) satisfies: [x^n] (1+x)^((n+1)^4) / A(x) = 0 for n&gt;0.
 * @author Gregory Morse
 */
public class A304399 extends A304184 {

  /** Construct the sequence. */
  public A304399() {
    super(n -> n.add(1).pow(4));
  }
}
