package irvine.oeis.a249;

/**
 * A249802 a(n) is the smallest prime q such that n(q-1)-1 is prime, that is, the smallest prime q so that n = (p+1)/(q-1) with p prime; or a(n) = -1 if no such q exists.
 * @author Gregory Morse
 */
public class A249802 extends A249800 {

  /** Construct the sequence. */
  public A249802() {
    super(-1, false);
  }
}
