package irvine.oeis.a249;

/**
 * A249803 Take smallest prime q such that n(q-1)-1 is prime (A249802), that is, the smallest prime q so that n = (p+1)/(q-1) with p prime; sequence gives values of p; or -1 if A249802(n) = -1.
 * @author Gregory Morse
 */
public class A249803 extends A249800 {

  /** Construct the sequence. */
  public A249803() {
    super(-1, true);
  }
}
