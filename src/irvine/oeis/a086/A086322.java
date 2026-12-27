package irvine.oeis.a086;

/**
 * A086322 Primes produced by repeated application of the formula p -&gt; (10p +- 3) starting at the prime 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A086322 extends A086321 {

  /** Construct the sequence. */
  public A086322() {
    super(10, 3);
  }
}
