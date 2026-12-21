package irvine.oeis.a326;

/**
 * A326434 E.g.f.: exp(-3) * Sum_{n&gt;=0} (exp(n*x) + 2)^n / n!.
 * @author Gregory Morse
 */
public class A326434 extends A326433 {

  /** Construct the sequence. */
  public A326434() {
    super(1, 2);
  }
}
