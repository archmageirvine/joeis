package irvine.oeis.a326;

/**
 * A326435 E.g.f.: exp(-4) * Sum_{n&gt;=0} (exp(n*x) + 3)^n / n!.
 * @author Gregory Morse
 */
public class A326435 extends A326433 {

  /** Construct the sequence. */
  public A326435() {
    super(1, 3);
  }
}
