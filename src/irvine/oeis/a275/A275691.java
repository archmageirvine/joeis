package irvine.oeis.a275;

/**
 * A275691 G.f. A(x) satisfies: 1 = ...(((((A(x) - x^2)^(1/2) - x^3)^(1/2) - x^4)^(1/2) - x^5)^(1/2) - x^6)^(1/2) -...- x^n)^(1/2) -..., an infinite series of nested square roots.
 * @author Gregory Morse
 */
public class A275691 extends A275690 {

  /** Construct the sequence. */
  public A275691() {
    super(2, 2);
  }
}
