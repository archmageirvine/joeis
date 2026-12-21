package irvine.oeis.a326;

/**
 * A326436 E.g.f.: exp(-5) * Sum_{n&gt;=0} (exp(n*x) + 4)^n / n!.
 * @author Gregory Morse
 */
public class A326436 extends A326433 {

  /** Construct the sequence. */
  public A326436() {
    super(1, 4);
  }
}
