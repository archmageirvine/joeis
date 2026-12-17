package irvine.oeis.a134;

/**
 * A134048 a(n) = [x^n] G(x)^( 2^(n+2) ) / 4^n, where G(x) is the g.f. of A134046 such that G(x) satisfies: [x^n] G(x)^(2^n) = 4^n for n&gt;=0.
 * @author Gregory Morse
 */
public class A134048 extends A134047 {

  /** Construct the sequence. */
  public A134048() {
    super(4);
  }
}
