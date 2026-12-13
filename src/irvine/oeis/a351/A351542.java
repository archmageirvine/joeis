package irvine.oeis.a351;

/**
 * A351542 Even numbers k that have an odd prime factor p such that p also divides sigma(k), but valuation(k,p) differs from valuation(sigma(k), p), and p does not divide A003961(k), where A003961 is fully multiplicative with a(p) = nextprime(p), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A351542 extends A351541 {

  /** Construct the sequence. */
  public A351542() {
    super(false);
  }
}
